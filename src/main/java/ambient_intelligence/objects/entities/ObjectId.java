package ambient_intelligence.objects.entities;

import org.springframework.beans.factory.annotation.Value;

import java.util.Objects;

public class ObjectId {
    private String objectId;

    @Value("${spring.application.name}")
    private String systemID;

    public ObjectId(){

    }

    public ObjectId(String objectId) {
        this.objectId = objectId;
    }

    public ObjectId(String objectId, String systemID) {
        this.objectId = objectId;
        this.systemID = systemID;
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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ObjectId other)) return false;
        return Objects.equals(objectId, other.objectId) && Objects.equals(systemID, other.systemID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(objectId, systemID);
    }
}
