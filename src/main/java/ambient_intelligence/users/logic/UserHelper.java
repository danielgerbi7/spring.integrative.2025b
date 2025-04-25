package ambient_intelligence.users.logic;

import ambient_intelligence.users.entities.UserId;

public class UserHelper {

    public static boolean isEmailValid(String email) {
        return email != null && !email.isEmpty(); //TODO: validate email address using regex
    }
    public static boolean isEmailValid(UserId userId) {
        return userId.getEmail() != null && isEmailValid(userId.getEmail());
    }
}
