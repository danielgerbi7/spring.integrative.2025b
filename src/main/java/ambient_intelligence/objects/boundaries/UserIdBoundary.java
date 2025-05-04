package ambient_intelligence.objects.boundaries;

import ambient_intelligence.users.entities.UserId;

public class UserIdBoundary {

    private UserId userId;

    public UserIdBoundary() {
    }

    public UserIdBoundary(UserId userId) {
        this.userId = userId;
    }

    public UserId getUserId() {
        return userId;
    }

    public void setUserId(UserId userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return userId.toString();
    }
}
