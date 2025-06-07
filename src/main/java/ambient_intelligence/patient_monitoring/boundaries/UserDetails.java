package ambient_intelligence.patient_monitoring.boundaries;

import ambient_intelligence.patient_monitoring.UserType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class UserDetails {
    private UserType type;

    public UserDetails() {
    }

    public UserDetails(UserType type) {
        this.type = type;
    }

    public UserType getType() {
        return type;
    }

    public void setType(UserType type) {
        this.type = type;
    }
}
