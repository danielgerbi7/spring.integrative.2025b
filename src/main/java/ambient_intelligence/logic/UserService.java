package ambient_intelligence.logic;

import ambient_intelligence.users.boundaries.UserBoundary;

public interface UserService {
    void updateUser(String systemID, String userEmail, UserBoundary forUpdate);
    UserBoundary getUser(String systemId, String userEmail);
    UserBoundary createUser(UserBoundary obj);
}
