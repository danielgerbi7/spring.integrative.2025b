package ambient_intelligence.users.logic;

import ambient_intelligence.data.UserEntity;


import ambient_intelligence.data.RoleType;
import ambient_intelligence.logic.UserService;
import ambient_intelligence.users.boundaries.UserBoundary;
import ambient_intelligence.users.entities.UserId;
import ambient_intelligence.users.error.UserBadRequestException;
import ambient_intelligence.users.error.UserUnauthorizedException;
import ambient_intelligence.users.interfaces.UserCrud;
import ambient_intelligence.objects.logic.ObjectLogicImpl;
import jakarta.annotation.PostConstruct;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import ambient_intelligence.logic.UserServiceWithPagination;
import ambient_intelligence.logic.UserServiceWithSearch;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserLogicImpl implements UserServiceWithSearch {
    private UserCrud userCrud;
    private String sysId;
    private UserConverter userConverter;
    private final Log logger = LogFactory.getLog(UserLogicImpl.class);
    @Autowired
    private ObjectLogicImpl objectLogic;

    public UserLogicImpl(UserCrud userCrud , UserConverter userConverter) {
        this.userCrud = userCrud;
        this.userConverter = userConverter;
    }

    @Value("${spring.application.name:default}")
    public void setSysId(String sysId) {
        this.sysId = sysId;
    }

    @PostConstruct
    public void init(){
        logger.info("*** UserLogic loaded with: " + sysId);
    }

    @Override
    @Transactional
    public UserBoundary createUser(UserBoundary user) {

        user.getUserId().setSystemID(sysId);

        checkIfUserExist(user.getUserId());
        UserEntity entity = userConverter.toEntity(user);

        validateUser(entity);

        entity = userCrud.save(entity);

        return userConverter.fromEntity(entity);
    }

    @Transactional
    @Override
    public void deleteAllUsers() {
    	userCrud.deleteAll();
    }

    @Transactional
    @Override
    public void deleteAllUsers(String userSystemID, String userEmail) {
        RoleType role = objectLogic.validateUser(userSystemID, userEmail);
        if (role != RoleType.ADMIN) {
            throw new UserUnauthorizedException("Only ADMIN can delete all users");
        }
        userCrud.deleteAll();
    }


    @Transactional(readOnly = true)
    @Override
    @Deprecated
    public List<UserBoundary> getAllUsers() {
        Iterable<UserEntity> it = userCrud.findAll();

        List<UserBoundary> rv = new ArrayList<>();
        for (UserEntity ent : it) {
            rv.add(userConverter.fromEntity(ent));
        }
        return rv;
    }

    @Transactional(readOnly = true)
    public void checkIfUserExist(UserId userId){
        Optional<UserEntity> user = userCrud.findById(userId.toString());
        if(user.isPresent()) throw new UserBadRequestException("This user already exists: " + userId);
    }


    private void validateUser(UserEntity user) {

        if(user.getUserId() == null) {
            throw new UserBadRequestException("UserId cannot be null");
        }

        UserId userId = UserHelper.getUserIdFromString(user.getUserId());
        if(!UserHelper.isEmailValid(userId)) {
            throw new UserBadRequestException("User should have a valid email");
        }

        if(user.getUsername() == null || user.getUsername().isEmpty()) {
            throw new UserBadRequestException("Username cannot be null");
        }

        if(user.getRole() == null) {
            throw new UserBadRequestException("User role cannot be null");
        }

        if(user.getAvatar() == null || user.getAvatar().isEmpty()) {
            throw new UserBadRequestException("User Avatar cannot be null");
        }
    }

    @Override
    @Transactional
    public void updateUser(String systemID, String userEmail, UserBoundary update) {
        UserEntity exiting = userCrud.findById(new UserId(userEmail, systemID).toString())
                .orElseThrow(() ->
                        new UserBadRequestException("No user to update with the email: " + userEmail + ", " + systemID));

        if (update.getUserId() != null) {
            //do nothing
        }

        if(update.getRole() != null){
            exiting.setRole(update.getRole());
        }else{
            throw new UserBadRequestException("User Role cannot be null");
        }

        if (update.getAvatar().isEmpty()){
            throw new UserBadRequestException("Avatar cannot be empty");
        }
        if(update.getAvatar() != null){
            exiting.setAvatar(update.getAvatar());
        }else {
            throw new UserBadRequestException("User Avatar cannot be null");
        }

        if (update.getUsername().isEmpty()){
            throw new UserBadRequestException("Username cannot be empty");
        }
        if(update.getUsername() != null) {
            exiting.setUsername(update.getUsername());
        }else{
            throw new UserBadRequestException("User Name cannot be null");
        }

        userCrud.save(exiting);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UserBoundary> login(String systemId, String userEmail) {
        Optional<UserEntity> entity = userCrud.findById(new UserId(userEmail, systemId).toString());

        return entity
                .map(userConverter::fromEntity);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<UserBoundary> getAllUsers(int size, int page) {
    	return this.userCrud
                .findAll(PageRequest.of(page, size, Sort.Direction.ASC, "username", "userId"))
                .stream()
                .map(userConverter::fromEntity)
                .toList();

    }

    @Override
    @Transactional(readOnly = true)
    public List<UserBoundary> getAllUsers(int size, int page, String userSystemID, String userEmail) {
        RoleType role = objectLogic.validateUser(userSystemID, userEmail);

        if (role == RoleType.ADMIN) {
            return getAllUsers( size,  page);
        } else {
            return getNonAdminUsers(size, page);
        }
    }

    @Transactional(readOnly = true)
    public List<UserBoundary> getNonAdminUsers(int page, int size) {
        return userCrud
                .findAllByRoleNot(RoleType.ADMIN, PageRequest.of(page, size, Sort.Direction.ASC, "username", "userId"))
                .stream()
                .map(userConverter::fromEntity)
                .toList();
    }

}




