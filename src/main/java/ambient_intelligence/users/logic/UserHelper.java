package ambient_intelligence.users.logic;

import ambient_intelligence.users.entities.UserId;

public class UserHelper {

    public static boolean isEmailValid(String email) {
        return email != null; //TODO: validate email address using regex
    }
}
