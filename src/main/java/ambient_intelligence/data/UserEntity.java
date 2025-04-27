package ambient_intelligence.data;

import ambient_intelligence.users.entities.UserId;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.springframework.data.keyvalue.annotation.KeySpace;

@Entity
@Table(name = "USERS")
public class UserEntity {
    @Id private String userId;
    private String username;
    private String avatar;
    private RoleType role;

    public UserEntity() {
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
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
        return "{userID=" + userId.toString() + ", username=" + username + ", avatar=" + avatar + ", role=" + role + "}";
    }
}
