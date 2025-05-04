package ambient_intelligence.objects.boundaries;


import ambient_intelligence.data.ObjectEntity;
import ambient_intelligence.objects.entities.ObjectId;
import ambient_intelligence.objects.entities.ObjectStatus;
import ambient_intelligence.objects.entities.ObjectType;
import ambient_intelligence.objects.logic.ObjectHelper;
import ambient_intelligence.users.logic.UserHelper;

import java.util.Date;
import java.util.Map;

public class ObjectBoundary {
    private ObjectId id;
    private ObjectType type;
    private String alias;
    private ObjectStatus status;
    private Boolean active;
    private Date creationTimestamp;
    private UserIdBoundary createdBy;
    private Map<String, Object> objectDetails;

    public ObjectBoundary() {
    }

    public ObjectBoundary(ObjectEntity entity){

//        if (entity.getId() != null) {
//            String[] objectId = entity.getId().split("-");
//            if(objectId.length >= 2)
//                this.id = new ObjectId(objectId[0], objectId[1]);
//        }else {
//            this.id = new ObjectId(null);
//        }

        this.id = ObjectHelper.StringToObjectID(entity.getId());
        this.type = entity.getType();
        this.alias = entity.getAlias();
        this.status = entity.getStatus();
        this.active = entity.getActive();
        this.creationTimestamp = entity.getCreationTimestamp();

        if (entity.getCreatedBy() != null) {
            this.createdBy = new UserIdBoundary(UserHelper.getUserIdFromString(entity.getCreatedBy()));
        }else{
            this.createdBy = new UserIdBoundary();
        }

        this.objectDetails = entity.getObjectDetails();
    }

    public ObjectBoundary(String alias, ObjectType type) {
        this.alias = alias;
        this.type = type;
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

    public ObjectEntity toEntity(){
        ObjectEntity entity = new ObjectEntity();

        if (this.getId() != null) {
            entity.setId(this.id.toString());
        } else {
            entity.setId("");
        }

        entity.setType(this.type);
        entity.setAlias(this.alias);
        entity.setStatus(this.status);
        entity.setActive(this.active);
        entity.setCreationTimestamp(this.creationTimestamp);

        if (this.createdBy != null) {
            entity.setCreatedBy(this.getCreatedBy().toString());
        }else{
            entity.setCreatedBy("");
        }

        entity.setObjectDetails(this.objectDetails);
        return entity;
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
