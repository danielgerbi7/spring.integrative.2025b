package ambient_intelligence.users.logic;

import ambient_intelligence.SystemConfig;
import ambient_intelligence.data.UserEntity;
import ambient_intelligence.logic.UserService;
import ambient_intelligence.users.boundaries.UserBoundary;
import ambient_intelligence.users.entities.UserId;
import ambient_intelligence.users.interfaces.UserCrud;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserLogicImpl implements UserService {
    private AtomicLong idGenerator;
    private UserCrud userCrud;
    private SystemConfig conf;

    public UserLogicImpl(/*UserCrud userCrud, */SystemConfig conf) {
        //this.userCrud = userCrud;
        this.conf = conf;
        this.idGenerator = new AtomicLong(1L);
    }

    @Override
    public UserBoundary createUser(UserBoundary obj) {

        UserEntity entity = obj.toEntity();
        entity.getUserId().setSystemID(conf.getSystemId());

        validateUser(entity);

        //userCrud.save(entity);

        return new UserBoundary(entity);
    }



    private void validateUser(UserEntity user) {
        if(user.getUserId() == null) {
            throw new RuntimeException("UserId cannot be null");
        }

        if(!UserHelper.isEmailValid(user.getUserId())) {
            throw new RuntimeException("User should have a valid email");
        }

        if(user.getUsername() == null) {
            throw new RuntimeException("Username cannot be null");
        }

        if(user.getRole() == null) {
            throw new RuntimeException("User role cannot be null");
        }

    }

    @Override
    public void updateUser(String systemID, String userEmail, UserBoundary forUpdate) {
        UserEntity exiting = userCrud.findById(new UserId(userEmail, systemID))
                .orElseThrow(() ->
                        new RuntimeException("No user to update with the email: " + userEmail + ", " + systemID));

        if (forUpdate.getUserId() != null) {
            //do nothing
        }

        if(forUpdate.getRole() != null){
            //do nothing
        }

        if(forUpdate.getAvatar() != null){
            exiting.setAvatar(forUpdate.getAvatar());
        }

        if(forUpdate.getUsername() != null){
            exiting.setUsername(forUpdate.getUsername());
        }

        //userCrud.save(exiting);
    }

    @Override
    public UserBoundary getUser(String systemId, String userEmail) {
        UserEntity entity = userCrud.findById(new UserId(userEmail, systemId))
                .orElseThrow(() -> new RuntimeException("Could not find object by email: " + userEmail));

        return new UserBoundary(entity);
    }
}




