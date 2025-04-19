package app.users.logic;

import app.users.entities.UserId;

public class UserHelper {

    public static boolean isEmailValid(UserId user){
        return user.getEmail() != null; //TODO: validate email address using regex
    }
}
