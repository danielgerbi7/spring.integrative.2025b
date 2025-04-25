package ambient_intelligence.users.boundaries;

import ambient_intelligence.data.RoleType;
import ambient_intelligence.data.UserEntity;
import ambient_intelligence.users.entities.UserId;
import ambient_intelligence.users.logic.UserHelper;

public class UserBoundary {
    private UserId userId;
    private String username;
    private String avatar;
    private RoleType role;

    public UserBoundary() {
    }

    public UserBoundary(UserEntity entity){

        if (entity.getUserId() != null) {

            this.userId = UserHelper.getUserIdFromString(entity.getUserId());
//            String[] arr = entity.getUserId().split("-");
//            if (arr.length == 2) {
//                this.userId = new UserId(arr[0], arr[1]);
//            } else {
//                this.userId = new UserId(arr[0]);
//            }
        }else {
            this.userId = new UserId(null);
        }

        this.role = entity.getRole();
        this.username = entity.getUsername();
        this.avatar = entity.getAvatar();

    }

    public RoleType getRole() {
        return role;
    }

    public void setRole(RoleType role) {
        this.role = role;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public UserId getUserId() {
        return userId;
    }

    public void setUserId(UserId userId) {
        this.userId = userId;
    }

    public UserEntity toEntity(){
        UserEntity entity = new UserEntity();

        if (this.getUserId() != null) {
            entity.setUserId(this.getUserId().toString());
        } else {
            entity.setUserId("");
        }

        entity.setRole(this.role);
        entity.setUsername(this.username);
        entity.setAvatar(this.avatar);

        return entity;
    }

    public String toString() {
        return "{userID=" + userId.toString() + ", username=" + username + ", avatar=" + avatar + ", role=" + role + "}";
    }
}

