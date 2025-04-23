package ambient_intelligence.users.logic;

import ambient_intelligence.SystemConfig;
import ambient_intelligence.data.UserEntity;
import ambient_intelligence.logic.UserService;
import ambient_intelligence.messages.boundaries.MessageBoundary;
import ambient_intelligence.users.boundaries.UserBoundary;
import ambient_intelligence.users.entities.UserId;
import ambient_intelligence.users.interfaces.UserCrud;
import org.springframework.stereotype.Service;

import java.util.Optional;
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
    public UserBoundary createUser(UserBoundary user) {

        UserEntity entity = user.toEntity();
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
    public void updateUser(String systemID, String userEmail, UserBoundary update) {
        UserEntity exiting = userCrud.findById(new UserId(userEmail, systemID))
                .orElseThrow(() ->
                        new RuntimeException("No user to update with the email: " + userEmail + ", " + systemID));

        if (update.getUserId() != null) {
            //do nothing
        }

        if(update.getRole() != null){
            //do nothing
        }

        if(update.getAvatar() != null){
            exiting.setAvatar(update.getAvatar());
        }

        if(update.getUsername() != null){
            exiting.setUsername(update.getUsername());
        }

        //userCrud.save(exiting);
    }

    @Override
    public Optional<UserBoundary> login(String systemId, String userEmail) {
        Optional<UserEntity> entity = userCrud.findById(new UserId(userEmail, systemId));

        return entity
                .map(UserBoundary::new);
    }
}




