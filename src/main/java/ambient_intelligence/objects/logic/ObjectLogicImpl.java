package ambient_intelligence.objects.logic;

import ambient_intelligence.data.ObjectEntity;
import ambient_intelligence.logic.ObjectServiceWithPagination;
import ambient_intelligence.objects.ObjectConvertor;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.entities.ObjectId;
import ambient_intelligence.objects.error.InvalidObjectException;
import ambient_intelligence.objects.error.ObjectNotFoundException;
import ambient_intelligence.objects.interfaces.ObjectCrud;
import ambient_intelligence.users.logic.UserHelper;
import jakarta.annotation.PostConstruct;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ObjectLogicImpl implements ObjectServiceWithPagination {
    private ObjectCrud objectCrud;
    private ObjectConvertor convertor;
    private String sysId;

    private final Log logger = LogFactory.getLog(ObjectLogicImpl.class);

    public ObjectLogicImpl(ObjectCrud objectCrud, ObjectConvertor objectConvertor) {
        this.objectCrud = objectCrud;
        this.convertor = objectConvertor;
    }

    @Value("${spring.application.name:default}")
    public void setSysId(String sysId) {
        this.sysId = sysId;
    }

    @PostConstruct
    public void init(){
        logger.info("*** ObjectLogic loaded with: " + sysId);
    }

    @Transactional
    @Override
    public ObjectBoundary create(ObjectBoundary object) {

        object.setId(new ObjectId(UUID.randomUUID().toString(), sysId));
        object.getCreatedBy().getUserId().setSystemID(sysId);

        ObjectEntity entity = convertor.toEntity(object);
        entity.setCreationTimestamp(new Date());
        validateObject(entity);

//        switch(entity.getType()){
//            case ABNORMAL_EVENT -> entity.setObjectDetails(Map.of(ObjectType.ABNORMAL_EVENT.name(), new AbnormalEvent()));
//            //default -> throw new IllegalStateException("Unexpected value: " + entity.getType());
//        }

        entity = objectCrud.save(entity);

        return convertor.fromEntity(entity);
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
        return entity.map(convertor::fromEntity);
    }


    @Override
    @Deprecated
    public List<ObjectBoundary> getAllObjects() {
        throw new InvalidObjectException("function getAllObjects is deprecated");
    }

    @Transactional
    @Override
    public void deleteAllObjects() {
        objectCrud.deleteAll();
    }

    @Transactional
    @Override
    public void bindObject(String parentSystemID, String parentObjectId, String childSystemID, String childObjectId) {
        ObjectEntity child = objectCrud.findById(new ObjectId(childObjectId, childSystemID).toString())
                .orElseThrow(() -> new ObjectNotFoundException("could not find child object with id: " + childObjectId + "-" + childSystemID));

        ObjectEntity parent = objectCrud.findById(new ObjectId(parentObjectId, parentSystemID).toString())
                .orElseThrow(() -> new ObjectNotFoundException("could not find parent object with id: " + parentObjectId + "-" + parentSystemID));

        child.setParent(parent);
        objectCrud.save(child);
    }

    @Deprecated
    @Override
    public List<ObjectBoundary> getChildren(String parentSystemID, String parentObjectId) {
        /*objectCrud.findById(new ObjectId(parentObjectId, parentSystemID).toString())
                .orElseThrow(() -> new ObjectNotFoundException("could not find parent object with id: " + parentObjectId + "-" + parentSystemID));

        return objectCrud
                .findAllByParent_id(new ObjectId(parentObjectId, parentSystemID).toString())
                .stream()
                .map(convertor::fromEntity)
                .toList();*/
        throw new InvalidObjectException("function getChildren is deprecated");
    }

    @Deprecated
    @Override
    public List<ObjectBoundary> getParents(String childSystemID, String childObjectId) {
        /*ObjectEntity child = objectCrud.findById(new ObjectId(childObjectId, childSystemID).toString())
                .orElseThrow(() -> new ObjectNotFoundException("could not find child object with id: " + childObjectId + "-" + childSystemID));

        ObjectEntity parent = child.getParent();

        if (parent != null)
            return List.of(convertor.fromEntity(child.getParent()));
        else
            return List.of();*/
        throw new InvalidObjectException("function getParents is deprecated");
    }

    @Override
    @Transactional(readOnly = true)
    public List<ObjectBoundary> getAllObjects(int size, int page) {
        return objectCrud.findAll(
                PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }
    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> getChildren(String parentSystemID, String parentObjectId, int size, int page) {
        objectCrud.findById(new ObjectId(parentObjectId, parentSystemID).toString())
                .orElseThrow(() -> new ObjectNotFoundException("could not find parent object with id: " + parentObjectId + "-" + parentSystemID));

        return objectCrud
                .findAllByParent_id(new ObjectId(parentObjectId, parentSystemID).toString(),PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }
    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> getParents(String childSystemID, String childObjectId, int size, int page) {
        ObjectEntity child = objectCrud.findById(new ObjectId(childObjectId, childSystemID).toString())
                .orElseThrow(() -> new ObjectNotFoundException("could not find child object with id: " + childObjectId + "-" + childSystemID));

        ObjectEntity parent = child.getParent();
        Pageable pageable = PageRequest.of(page,size);

        long offset = pageable.getOffset();

        if (parent != null && offset <= 0)
            return List.of(convertor.fromEntity(child.getParent()));
        else
            return List.of();
    }
}
