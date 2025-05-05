package ambient_intelligence.objects;

import ambient_intelligence.data.ObjectEntity;
import ambient_intelligence.logic.Convertor;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.boundaries.UserIdBoundary;
import ambient_intelligence.objects.logic.ObjectHelper;
import ambient_intelligence.users.logic.UserHelper;
import org.springframework.stereotype.Component;

@Component
public class ObjectConvertor implements Convertor<ObjectEntity, ObjectBoundary> {

    @Override
    public ObjectEntity toEntity(ObjectBoundary boundary) {
        ObjectEntity entity = new ObjectEntity();

        if (boundary.getId() != null) {
            entity.setId(boundary.getId().toString());
        } else {
            entity.setId("");
        }

        entity.setType(boundary.getType());
        entity.setAlias(boundary.getAlias());
        entity.setStatus(boundary.getStatus());
        entity.setActive(boundary.getActive());
        entity.setCreationTimestamp(boundary.getCreationTimestamp());

        if (boundary.getCreatedBy() != null) {
            entity.setCreatedBy(boundary.getCreatedBy().toString());
        } else {
            entity.setCreatedBy("");
        }

        entity.setObjectDetails(boundary.getObjectDetails());
        return entity;
    }

    @Override
    public ObjectBoundary fromEntity(ObjectEntity entity) {
        ObjectBoundary boundary = new ObjectBoundary();

        boundary.setId(ObjectHelper.StringToObjectID(entity.getId()));
        boundary.setType(entity.getType());
        boundary.setAlias(entity.getAlias());
        boundary.setStatus(entity.getStatus());
        boundary.setActive(entity.getActive());
        boundary.setCreationTimestamp(entity.getCreationTimestamp());

        if (entity.getCreatedBy() != null) {
            boundary.setCreatedBy(new UserIdBoundary(UserHelper.getUserIdFromString(entity.getCreatedBy())));
        } else {
            boundary.setCreatedBy(new UserIdBoundary());
        }

        boundary.setObjectDetails(entity.getObjectDetails());
        
        return boundary;
    }
}
