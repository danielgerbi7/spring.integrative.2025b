package ambient_intelligence.users.logic;

import ambient_intelligence.users.entities.UserId;

public class UserHelper {

    public static boolean isEmailValid(UserId user){
        return user.getEmail() != null; //TODO: validate email address using regex
    }
}
