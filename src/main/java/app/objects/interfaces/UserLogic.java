package app.objects.interfaces;

import app.objects.boundaries.UserBoundary;

public interface UserLogic {
    void updateObject(String systemID, String userEmail, UserBoundary forUpdate);
    UserBoundary getUser(String systemId, String userEmail);
}
