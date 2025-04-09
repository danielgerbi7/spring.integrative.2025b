package app.objects.boundaries;

import app.objects.entities.RoleType;
import app.objects.entities.UserEntity;
import app.objects.entities.UserID;

public class UserBoundary {
    private UserID userID;
    private String username;
    private String avatar;
    private RoleType role;

    public UserBoundary() {
    }

    public UserBoundary(UserEntity entity){

        if (entity.getUserID() != null) {
            this.userID = entity.getUserID();
        }else {
            this.userID = new UserID(null);
        }

        this.role = entity.getRole();
        this.username = entity.getUsername();
        this.avatar = entity.getAvatar();

    }

    public UserBoundary(String email, String username, String avatar, RoleType role) {
        this.userID = new UserID(email);
        this.username = username;
        this.avatar = avatar;
        this.role = role;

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

    public UserID getUserID() {
        return userID;
    }

    public void setUserID(UserID userID) {
        this.userID = userID;
    }

    public UserEntity toEntity(){
        UserEntity entity = new UserEntity();

        if (this.getUserID() != null) {
            entity.setUserID(this.getUserID());
        } else {
            entity.setUserID(new UserID(null));
        }

        entity.setRole(this.role);
        entity.setUsername(this.username);
        entity.setAvatar(this.avatar);

        return entity;
    }

    public String toString() {
        return "{userID=" + userID.toString() + ", username=" + username + ", avatar=" + avatar + ", role=" + role + "}";
    }
}

