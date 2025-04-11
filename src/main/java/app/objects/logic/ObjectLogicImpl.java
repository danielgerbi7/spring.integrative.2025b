package app.objects.Logic;

import app.objects.boundaries.ObjectBoundary;
import app.objects.entities.AbnormalEvent;
import app.objects.entities.ObjectEntity;
import app.objects.entities.ObjectId;
import app.objects.entities.ObjectType;
import app.objects.interfaces.ObjectCrud;
import app.objects.interfaces.ObjectLogic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ObjectLogicImpl implements ObjectLogic {
    private AtomicLong idGenerator;
    private ObjectCrud objectCrud;

    @Value("${spring.application.name}")
    private String systemID;

    public ObjectLogicImpl(ObjectCrud objectCrud) {
        this.objectCrud = objectCrud;
        this.idGenerator = new AtomicLong(1L);
    }

    @Override
    public ObjectBoundary createObject(ObjectBoundary obj) {

        ObjectEntity entity = obj.toEntity();
        entity.getId().setSystemID(systemID);
        entity.getId().setObjectId(String.valueOf(idGenerator.getAndIncrement()));
        entity.getCreatedBy().setSystemID(systemID);
        entity.setCreationTimestamp(new Date());

        //example behavior
        switch(entity.getType()){
            case ABNORMAL_EVENT -> entity.setObjectDetails(Map.of(ObjectType.ABNORMAL_EVENT.name(), new AbnormalEvent()));
            default -> throw new IllegalStateException("Unexpected value: " + entity.getType());
        }

        objectCrud.save(entity);

        return new ObjectBoundary(entity);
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

        objectCrud.save(exiting);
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
