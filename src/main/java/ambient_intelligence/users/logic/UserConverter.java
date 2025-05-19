package ambient_intelligence.users.logic;

import ambient_intelligence.data.UserEntity;
import ambient_intelligence.logic.Convertor;
import ambient_intelligence.objects.boundaries.UserIdBoundary;
import ambient_intelligence.users.boundaries.NewUserBoundary;
import ambient_intelligence.users.boundaries.UserBoundary;
import ambient_intelligence.users.entities.UserId;
import org.springframework.stereotype.Component;

@Component
public class UserConverter implements Convertor<UserEntity, UserBoundary> {

    @Override
    public UserEntity toEntity(UserBoundary boundary) {
        UserEntity entity = new UserEntity();

        if (boundary.getUserId() != null) {
            entity.setUserId(boundary.getUserId().toString());
        } else {
            entity.setUserId("");
        }

        entity.setRole(boundary.getRole());
        entity.setUsername(boundary.getUsername());
        entity.setAvatar(boundary.getAvatar());

        return entity;
    }

    @Override
    public UserBoundary fromEntity(UserEntity entity) {
        UserBoundary boundary = new UserBoundary();

        if (entity.getUserId() != null) {
            boundary.setUserId(UserHelper.getUserIdFromString(entity.getUserId()));
        } else {
            boundary.setUserId(null);
        }

        boundary.setRole(entity.getRole());
        boundary.setUsername(entity.getUsername());
        boundary.setAvatar(entity.getAvatar());

        return boundary;
    }

    public UserBoundary fromBoundary(NewUserBoundary Nboundary) {
        UserBoundary boundary = new UserBoundary();
        boundary.setUserId(UserHelper.getUserIdFromString(new UserId(Nboundary.getEmail()).toString()));

        boundary.setUsername(Nboundary.getUsername());
        boundary.setAvatar(Nboundary.getAvatar());
        boundary.setRole(Nboundary.getRole());
        return boundary;

    }

}
