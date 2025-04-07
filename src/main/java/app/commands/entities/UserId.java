package app.commands.entities;

import org.springframework.beans.factory.annotation.Value;

public class UserId {
    private String email;

    @Value("${spring.application.name}")
    private String systemID;

    public UserId(String email) {
        this.email = email;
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

    @Override
    public String toString() {
        return "{" +
                "email='" + email +
                ", systemID='" + systemID +
                '}';
    }
}
