package ambient_intelligence.objects.boundaries;


import ambient_intelligence.objects.entities.ObjectId;
import ambient_intelligence.users.entities.UserId;

import java.util.Date;
import java.util.Map;

public class ObjectBoundary {
    private ObjectId id;
    private String type;
    private String alias;
    private String status;
    private Boolean active;
    private Date creationTimestamp;
    private UserIdBoundary createdBy;
    private Map<String, Object> objectDetails;

    public ObjectBoundary() {
    }

    public ObjectBoundary(boolean active) {
        this.active = active;
    }

    public ObjectBoundary(String alias, String type, String status, boolean active, UserId userId) {
        this.alias = alias;
        this.type = type;
        this.status = status;
        this.active = active;
        this.createdBy = new UserIdBoundary(userId);
    }

    public ObjectBoundary(String alias, String type, String status, boolean active, UserId userId, Map<String, Object> objectDetails) {
        this(alias, type, status, active, userId);
        this.objectDetails = objectDetails;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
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

    public UserIdBoundary getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(UserIdBoundary createdBy) {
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
