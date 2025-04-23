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

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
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
    public ObjectBoundary createObject(ObjectBoundary obj) {

        ObjectEntity entity = obj.toEntity();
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

        if(!UserHelper.isEmailValid(obj.getCreatedBy().getEmail())) {
            throw new RuntimeException("Creator should have a valid email");
        }
    }

    @Override
    public void updateObject(String systemID, String objectId, ObjectBoundary forUpdate) {
        ObjectEntity exiting = objectCrud.findById(new ObjectId(objectId, systemID))
                .orElseThrow(() ->
                    new RuntimeException("No object to update with the id: " + objectId + ", " + systemID)
                );

        if (forUpdate.getId() != null) {
            //do nothing
        }

        if(forUpdate.getType() != null){
            //do nothing
        }

        if(forUpdate.getAlias() != null){
            exiting.setAlias(forUpdate.getAlias());
        }

        if(forUpdate.getStatus() != null){
            exiting.setStatus(forUpdate.getStatus());
        }

        if(forUpdate.getActive() != null){
            exiting.setActive(forUpdate.getActive());
        }

        if(forUpdate.getCreatedBy() != null){
            //do nothing
        }

        if(forUpdate.getCreationTimestamp() != null){
            //do nothing
        }

        if (forUpdate.getObjectDetails() != null){
            exiting.setObjectDetails(forUpdate.getObjectDetails());
        }

        //objectCrud.save(exiting);
    }

    @Override
    public ObjectBoundary getObject(String systemID, String objectId) {
        ObjectEntity entity = objectCrud.findById(new ObjectId(objectId, systemID))
                .orElseThrow(() -> new RuntimeException("Could not find object by id: " + objectId));

        return new ObjectBoundary(entity);
    }

    @Override
    public List<ObjectBoundary> getAll() {
        Iterable<ObjectEntity> it = objectCrud.findAll();

        List<ObjectBoundary> rv = new ArrayList<>();
        for (ObjectEntity ent : it) {
            rv.add(new ObjectBoundary(ent));
        }
        return rv;
    }
}
