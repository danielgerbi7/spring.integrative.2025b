package ambient_intelligence.data;

import ambient_intelligence.objects.entities.ObjectId;
import ambient_intelligence.objects.entities.ObjectStatus;
import ambient_intelligence.objects.entities.ObjectType;
import ambient_intelligence.users.entities.UserId;
import org.springframework.data.annotation.Id;
import org.springframework.data.keyvalue.annotation.KeySpace;

import java.util.Date;
import java.util.Map;

@KeySpace("objects")
public class ObjectEntity {
    @Id private ObjectId id;
    private ObjectType type;
    private String alias;
    private ObjectStatus status;
    private Boolean active;
    private Date creationTimestamp;
    private UserId createdBy;
    private Map<String, Object> objectDetails;

    public ObjectEntity() {
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public ObjectType getType() {
        return type;
    }

    public void setType(ObjectType type) {
        this.type = type;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public ObjectStatus getStatus() {
        return status;
    }

    public void setStatus(ObjectStatus status) {
        this.status = status;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Date getCreationTimestamp() {
        return creationTimestamp;
    }

    public void setCreationTimestamp(Date creationTimestamp) {
        this.creationTimestamp = creationTimestamp;
    }

    public UserId getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(UserId createdBy) {
        this.createdBy = createdBy;
    }

    public Map<String, Object> getObjectDetails() {
        return objectDetails;
    }

    public void setObjectDetails(Map<String, Object> objectDetails) {
        this.objectDetails = objectDetails;
    }

    @Override
    public String toString() {
        return "{" +
                "id=" + id +
                ", type=" + type +
                ", alias='" + alias +
                ", status=" + status +
                ", active=" + active +
                ", creationTimestamp=" + creationTimestamp +
                ", createdBy=" + createdBy +
                ", objectDetails=" + objectDetails +
                '}';
    }
}
