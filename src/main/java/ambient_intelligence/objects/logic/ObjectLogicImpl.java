package ambient_intelligence.objects.logic;

import ambient_intelligence.SystemConfig;
import ambient_intelligence.data.ObjectEntity;
import ambient_intelligence.logic.ObjectService;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.entities.AbnormalEvent;
import ambient_intelligence.objects.entities.ObjectId;
import ambient_intelligence.objects.entities.ObjectType;
import ambient_intelligence.objects.interfaces.ObjectCrud;
import ambient_intelligence.users.logic.UserHelper;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ObjectLogicImpl implements ObjectService {
    private AtomicLong idGenerator;
    private ObjectCrud objectCrud;
    private SystemConfig conf;

    public ObjectLogicImpl(/*ObjectCrud objectCrud,*/ SystemConfig conf) {
        //this.objectCrud = objectCrud;
        this.conf = conf;
        this.idGenerator = new AtomicLong(1L);
    }

    @Override
    public ObjectBoundary create(ObjectBoundary object) {

        ObjectEntity entity = object.toEntity();
        entity.getId().setSystemID(conf.getSystemId());
        entity.getId().setObjectId(String.valueOf(idGenerator.getAndIncrement()));
        entity.getCreatedBy().setSystemID(conf.getSystemId());
        entity.setCreationTimestamp(new Date());

        validateObject(entity);

        //TODO: replace stub with system objects in the next sprint
        switch(entity.getType()){
            case ABNORMAL_EVENT -> entity.setObjectDetails(Map.of(ObjectType.ABNORMAL_EVENT.name(), new AbnormalEvent()));
            //default -> throw new IllegalStateException("Unexpected value: " + entity.getType());
        }

        //objectCrud.save(entity);

        return new ObjectBoundary(entity);
    }

    private void validateObject(ObjectEntity obj) {
        if (obj.getType() == null) {
            throw new RuntimeException("Type must be defined");
        }

        if (obj.getCreatedBy() == null) {
            throw new RuntimeException("Object should have a valid creator");
        }

        if (obj.getStatus() == null) {
            throw new RuntimeException("Status must be defined");
        }

        if(!UserHelper.isEmailValid(obj.getCreatedBy())) {
            throw new RuntimeException("Creator should have a valid email");
        }
    }

    @Override
    public void updateObject(String systemID, String objectId, ObjectBoundary update) {
        ObjectEntity exiting = objectCrud.findById(new ObjectId(objectId, systemID))
                .orElseThrow(() ->
                    new RuntimeException("No object to update with the id: " + objectId + ", " + systemID)
                );

        if (update.getId() != null) {
            //do nothing
        }

        if(update.getType() != null){
            //do nothing
        }

        if(update.getAlias() != null){
            exiting.setAlias(update.getAlias());
        }

        if(update.getStatus() != null){
            exiting.setStatus(update.getStatus());
        }

        if(update.getActive() != null){
            exiting.setActive(update.getActive());
        }

        if(update.getCreatedBy() != null){
            //do nothing
        }

        if(update.getCreationTimestamp() != null){
            //do nothing
        }

        if (update.getObjectDetails() != null){
            exiting.setObjectDetails(update.getObjectDetails());
        }

        //objectCrud.save(exiting);
    }

    @Override
    public Optional<ObjectBoundary> getSpecificObject(String systemID, String objectId) {
        Optional<ObjectEntity> entity = objectCrud.findById(new ObjectId(objectId, systemID));
        return entity.map(ObjectBoundary::new);
    }

    @Override
    public List<ObjectBoundary> getAllObjects() {
        Iterable<ObjectEntity> it = objectCrud.findAll();

        List<ObjectBoundary> rv = new ArrayList<>();
        for (ObjectEntity ent : it) {
            rv.add(new ObjectBoundary(ent));
        }
        return rv;
    }

    @Override
    public void deleteAllObjects() {
        //TODO move delete from admin logic
    }

    @Override
    public void bindObject(String parentSystemID, String parentObjectId, String childSystemID, String childObjectId) {
        //TODO
    }

    @Override
    public List<ObjectBoundary> getChildren(String parentSystemID, String parentObjectId) {
        //TODO
        return List.of();
    }

    @Override
    public List<ObjectBoundary> getParents(String childSystemID, String childObjectId) {
        //TODO
        return List.of();
    }
}
