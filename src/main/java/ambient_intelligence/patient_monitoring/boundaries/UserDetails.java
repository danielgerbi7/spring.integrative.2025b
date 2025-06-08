package ambient_intelligence.patient_monitoring.boundaries;

import ambient_intelligence.patient_monitoring.UserType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDetails {
    private UserType type;
    private String passwordHash;

    public UserDetails() {
    }

    public UserDetails(UserType type, String passwordHash) {
        this.type = type;
        this.passwordHash = passwordHash;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public UserType getType() {
        return type;
    }

    public void setType(UserType type) {
        this.type = type;
    }
}
