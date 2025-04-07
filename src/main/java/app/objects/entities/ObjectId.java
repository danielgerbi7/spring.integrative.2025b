package app.objects.entities;

import org.springframework.beans.factory.annotation.Value;

public class ObjectId {
    private String objectId;

    @Value("${spring.application.name}")
    private String systemID;

    public ObjectId(String objectId) {
        this.objectId = objectId;
    }

    public String getObjectId() {
        return objectId;
    }

    public void setObjectId(String objectId) {
        this.objectId = objectId;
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
                "objectId='" + objectId +
                ", systemID='" + systemID +
                '}';
    }
}
