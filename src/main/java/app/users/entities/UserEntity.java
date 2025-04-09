package app.users.entities;

public class UserEntity {
    private UserId userID;
    private String username;
    private String avatar;
    private RoleType role;

    public UserEntity() {
    }

    public UserId getUserID() {
        return userID;
    }

    public void setUserID(UserId userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public RoleType getRole() {
        return role;
    }

    public void setRole(RoleType role) {
        this.role = role;
    }

    public String toString() {
        return "{userID=" + userID.toString() + ", username=" + username + ", avatar=" + avatar + ", role=" + role + "}";
    }
}
