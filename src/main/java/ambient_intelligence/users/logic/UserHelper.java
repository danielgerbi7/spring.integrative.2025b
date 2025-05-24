package ambient_intelligence.users.logic;

import ambient_intelligence.users.entities.UserId;

public class UserHelper {

    public static final String ID_DELIM = ":";

    public static boolean isEmailValid(String email) {
        return email != null && !email.isEmpty(); //TODO: validate email address using regex
    }

    public static boolean isEmailValid(UserId userId) {
        return userId.getEmail() != null && isEmailValid(userId.getEmail());
    }

    public static UserId getUserIdFromString(String userId) {
        String[] parts = userId.split(ID_DELIM);
        if (parts.length != 2) {
            return new UserId(null);
        }
        return new UserId(parts[0], parts[1]);
    }
}
