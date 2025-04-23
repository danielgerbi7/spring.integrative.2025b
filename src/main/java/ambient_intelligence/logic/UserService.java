package ambient_intelligence.logic;

import ambient_intelligence.users.boundaries.UserBoundary;

import java.util.Optional;

public interface UserService {
    void updateUser(String systemID, String userEmail, UserBoundary update);
    Optional<UserBoundary> login(String systemId, String userEmail);
    UserBoundary createUser(UserBoundary user);
    //void deleteAllUsers(String systemId, String userEmail);
    //List<UserBoundary> getAllUsers(String systemId);
}
