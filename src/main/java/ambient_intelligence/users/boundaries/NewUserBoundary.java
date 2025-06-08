package ambient_intelligence.users.boundaries;

import ambient_intelligence.data.RoleType;
import ambient_intelligence.users.entities.UserId;

public class NewUserBoundary {
    private String email;
    private RoleType role;
    private String username;
    private String avatar;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public RoleType getRole() {
        return role;
    }

    public void setRole(RoleType role) {
        this.role = role;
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

    public String toString() {
        return "Email: " + email + ", Role: " + role + ", Username: " + username + ", Avatar: " + avatar;
    }
}
