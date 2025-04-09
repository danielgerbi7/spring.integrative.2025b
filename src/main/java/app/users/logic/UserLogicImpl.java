package app.users.logic;

import app.users.boundaries.UserBoundary;
import app.users.entities.UserEntity;
import app.users.entities.UserId;
import app.users.interfaces.UserCrud;
import app.users.interfaces.UserLogic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserLogicImpl implements UserLogic {
    private AtomicLong idGenerator;
    private UserCrud userCrud;

    @Value("${spring.application.name}")
    private String systemID;

    public UserLogicImpl(UserCrud userCrud) {
        this.userCrud = userCrud;
        this.idGenerator = new AtomicLong(1L);
    }

    @Override
    public UserBoundary createUser(UserBoundary obj) {

        UserEntity entity = obj.toEntity();
        entity.getUserId().setSystemID(systemID);

        userCrud.save(entity);

        return new UserBoundary(entity);
    }

    @Override
    public void updateObject(String systemID, String userEmail, UserBoundary forUpdate) {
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

        userCrud.save(exiting);
    }

    @Override
    public UserBoundary getUser(String systemId, String userEmail) {
        UserEntity entity = userCrud.findById(new UserId(userEmail, systemID))
                .orElseThrow(() -> new RuntimeException("Could not find object by email: " + userEmail));

        return new UserBoundary(entity);
    }
}




