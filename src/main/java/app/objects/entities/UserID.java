package app.objects.entities;

import org.springframework.beans.factory.annotation.Value;

import java.util.Objects;

public class UserID {
    private String email;

    @Value("${spring.application.name}")
    private String systemID;

    public UserID(String email) {
        this.email = email;
    }

    public UserID(String email, String systemID) {
        this.email = email;
        this.systemID = systemID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSystemID() {
        return systemID;
    }

    public void setSystemID(String systemID) {
        this.systemID = systemID;
    }

    public String toString() {
        return "{email=" + email + ", systemID=" + systemID + "}";
    }
}
