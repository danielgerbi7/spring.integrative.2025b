package app.users.interfaces;

import app.users.boundaries.UserBoundary;

public interface UserLogic {
    void updateObject(String systemID, String userEmail, UserBoundary forUpdate);
    UserBoundary getUser(String systemId, String userEmail);
    UserBoundary createUser(UserBoundary obj);
}
