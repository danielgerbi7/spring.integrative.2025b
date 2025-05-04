package ambient_intelligence.objects.logic;

import ambient_intelligence.SystemConfig;
import ambient_intelligence.data.IdGeneratorEntity;
import ambient_intelligence.data.ObjectEntity;
import ambient_intelligence.logic.ObjectService;
import ambient_intelligence.messages.interfaces.IdGeneratorEntityCrud;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.entities.AbnormalEvent;
import ambient_intelligence.objects.entities.ObjectId;
import ambient_intelligence.objects.entities.ObjectType;
import ambient_intelligence.objects.error.InvalidObjectException;
import ambient_intelligence.objects.error.ObjectNotFoundException;
import ambient_intelligence.objects.interfaces.ObjectCrud;
import ambient_intelligence.users.logic.UserHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class ObjectLogicImpl implements ObjectService {
    private IdGeneratorEntityCrud idGenerator;
    private ObjectCrud objectCrud;
    private SystemConfig conf;

    public ObjectLogicImpl(ObjectCrud objectCrud, IdGeneratorEntityCrud idGenerator, SystemConfig conf) {
        this.objectCrud = objectCrud;
        this.conf = conf;
        this.idGenerator = idGenerator;
    }


    @Transactional
    @Override
    public ObjectBoundary create(ObjectBoundary object) {

        IdGeneratorEntity idEntity =
                this.idGenerator.save(new IdGeneratorEntity());
        object.setId(new ObjectId(idEntity.getId().toString(), conf.getSystemId()));
        object.getCreatedBy().getUserId().setSystemID(conf.getSystemId());
        this.idGenerator.delete(idEntity);

        ObjectEntity entity = object.toEntity();
        entity.setCreationTimestamp(new Date());
        validateObject(entity);

        //TODO: replace stub with system objects in the next sprint
        switch(entity.getType()){
            case ABNORMAL_EVENT -> entity.setObjectDetails(Map.of(ObjectType.ABNORMAL_EVENT.name(), new AbnormalEvent()));
            //default -> throw new IllegalStateException("Unexpected value: " + entity.getType());
        }

        entity = objectCrud.save(entity);

        return new ObjectBoundary(entity);
    }


    private void validateObject(ObjectEntity obj) {
        if (obj.getType() == null) {
            throw new InvalidObjectException("Type must be defined");
        }

        if (obj.getCreatedBy() == null) {
            throw new InvalidObjectException("Object should have a valid creator");
        }

        if (obj.getStatus() == null) {
            throw new InvalidObjectException("Status must be defined");
        }

        if(!UserHelper.isEmailValid(obj.getCreatedBy())) {
            throw new InvalidObjectException("Creator should have a valid email");
        }
    }

    @Transactional
    @Override
    public void updateObject(String systemID, String objectId, ObjectBoundary update) {
        ObjectEntity exiting = objectCrud.findById(new ObjectId(objectId, systemID).toString())
                .orElseThrow(() ->
                    new ObjectNotFoundException("No object to update with the id: " + objectId + ", " + systemID)
                );

        if (update.getId() != null) {
            //do nothing
        }

        if(update.getType() != null){
            exiting.setType(update.getType());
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

        objectCrud.save(exiting);
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<ObjectBoundary> getSpecificObject(String systemID, String objectId) {
        Optional<ObjectEntity> entity = objectCrud.findById(new ObjectId(objectId, systemID).toString());
        return entity.map(ObjectBoundary::new);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> getAllObjects() {
        Iterable<ObjectEntity> it = objectCrud.findAll();

        List<ObjectBoundary> rv = new ArrayList<>();
        for (ObjectEntity ent : it) {
            rv.add(new ObjectBoundary(ent));
        }
        return rv;
    }

    @Transactional
    @Override
    public void deleteAllObjects() {
        objectCrud.deleteAll();
    }

    @Transactional
    @Override
    public void bindObject(String parentSystemID, String parentObjectId, String childSystemID, String childObjectId) {
        //TODO
    }

    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> getChildren(String parentSystemID, String parentObjectId) {
        //TODO
        return List.of();
    }

    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> getParents(String childSystemID, String childObjectId) {
        //TODO
        return List.of();
    }
}
