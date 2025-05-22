package ambient_intelligence.users.boundaries;

import ambient_intelligence.data.RoleType;
import ambient_intelligence.users.entities.UserId;

public class UserBoundary {
    private UserId userId;
    private RoleType role;
    private String username;
    private String avatar;

    public UserBoundary() {
    }

    public UserBoundary(UserId userId, RoleType role, String username) {
        this.role = role;
        this.userId = userId;
        this.username = username;
        this.avatar = "test";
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


    public String toString() {
        return "{userID=" + userId + ", username=" + username + ", avatar=" + avatar + ", role=" + role + "}";
    }
}

