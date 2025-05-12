package ambient_intelligence.users.entities;
import ambient_intelligence.users.error.UserBadRequestException;

import java.util.Objects;
import java.util.regex.Pattern;

import static ambient_intelligence.users.logic.UserHelper.ID_DELIM;

public class UserId {
    // Email validation regex
    private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    private String email;
    private String systemID;

    public UserId() {
    }

    public UserId(String email) {
        setEmail(email);
    }

    public UserId(String email, String systemID) {
        setEmail(email);
        this.systemID = systemID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (!isValidEmail(email)) {
            throw new UserBadRequestException("Invalid email format: " + email);
        }
        this.email = email;
    }


    public String getSystemID() {
        return systemID;
    }

    public void setSystemID(String systemID) {
        this.systemID = systemID;
    }

    private boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    @Override
    public String toString() {
        return email + ID_DELIM + systemID;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof UserId other)) return false;
        return Objects.equals(email, other.email) && Objects.equals(systemID, other.systemID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email, systemID);
    }
}
