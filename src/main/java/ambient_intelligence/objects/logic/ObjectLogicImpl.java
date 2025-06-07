package ambient_intelligence.objects.logic;

import ambient_intelligence.data.ObjectEntity;
import ambient_intelligence.data.RoleType;
import ambient_intelligence.data.UserEntity;
import ambient_intelligence.logic.ObjectServiceWithSearch;
import ambient_intelligence.objects.ObjectConvertor;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.boundaries.UserIdBoundary;
import ambient_intelligence.objects.entities.ObjectId;
import ambient_intelligence.objects.error.InvalidObjectException;
import ambient_intelligence.objects.error.ObjectNotFoundException;
import ambient_intelligence.objects.interfaces.ObjectCrud;
import ambient_intelligence.users.entities.UserId;
import ambient_intelligence.users.error.UserUnauthorizedException;
import ambient_intelligence.users.interfaces.UserCrud;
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
public class ObjectLogicImpl implements ObjectServiceWithSearch {
    private ObjectCrud objectCrud;
    private UserCrud userCrud;
    private ObjectConvertor convertor;
    private String sysId;

    private final Log logger = LogFactory.getLog(ObjectLogicImpl.class);

    public ObjectLogicImpl(ObjectCrud objectCrud, ObjectConvertor objectConvertor, UserCrud userCrud) {
        this.objectCrud = objectCrud;
        this.convertor = objectConvertor;
        this.userCrud = userCrud;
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
        //object.getCreatedBy().getUserId().setSystemID(sysId);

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
        if (obj.getType() == null || obj.getType().isEmpty()) {
            throw new InvalidObjectException("Type must be defined");
        }

        if (obj.getCreatedBy() == null) {
            throw new InvalidObjectException("Object should have a valid creator");
        }

        if (obj.getStatus() == null || obj.getStatus().isEmpty()) {
            throw new InvalidObjectException("Status must be defined");
        }

        if (obj.getAlias() == null || obj.getAlias().isEmpty()) {
            throw new InvalidObjectException("Alias must be defined");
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

    @Transactional(readOnly = true)
    public Optional<ObjectBoundary> getSpecificActiveObject(String systemID, String objectId) {
        Optional<ObjectEntity> entity = objectCrud.findByIdAndActiveIsTrue(new ObjectId(objectId, systemID).toString());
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
        throw new InvalidObjectException("function getChildren is deprecated");
    }

    @Deprecated
    @Override
    public List<ObjectBoundary> getParents(String childSystemID, String childObjectId) {
        throw new InvalidObjectException("function getParents is deprecated");
    }

    //pagination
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
                .orElseThrow(() -> new ObjectNotFoundException("could not find parent object with id: " + parentObjectId));

        return objectCrud
                .findAllByParent_id(new ObjectId(parentObjectId, parentSystemID).toString(),
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> getActiveChildren(String parentSystemID, String parentObjectId, int size, int page) {
        objectCrud.findByIdAndActiveIsTrue(new ObjectId(parentObjectId, parentSystemID).toString())
                .orElseThrow(() -> new ObjectNotFoundException("could not find parent object with id: " + parentObjectId));

        return objectCrud
                .findAllByParent_idAndActiveIsTrue(new ObjectId(parentObjectId, parentSystemID).toString(),
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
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

        //fake pagination because we only have one parent
        long offset = pageable.getOffset();

        if (parent != null && offset <= 0)
            return List.of(convertor.fromEntity(parent));
        else
            return List.of();
    }


    @Transactional(readOnly = true)
    public List<ObjectBoundary> getActiveParents(String childSystemID, String childObjectId, int size, int page) {
        ObjectEntity child = objectCrud.findByIdAndActiveIsTrue(new ObjectId(childObjectId, childSystemID).toString())
                .orElseThrow(() -> new ObjectNotFoundException("could not find child object with id: " + childObjectId + "-" + childSystemID));

        ObjectEntity parent = child.getParent();
        Pageable pageable = PageRequest.of(page,size);

        //fake pagination because we only have one parent
        long offset = pageable.getOffset();

        if (parent != null && offset <= 0 && parent.getActive())
            return List.of(convertor.fromEntity(parent));
        else
            return List.of();
    }

    //user validation
    @Transactional(readOnly = true)
    public RoleType validateUser(String userSystemID, String userEmail) {
        if (userSystemID == null || userEmail == null) {
            throw new UserUnauthorizedException("User system ID and email must be provided");
        }

        UserEntity user = userCrud.findById(new UserId(userEmail, userSystemID).toString())
                .orElseThrow(() -> new UserUnauthorizedException("User not found with email: " + userEmail));

        RoleType role = user.getRole();

        if (role != RoleType.OPERATOR && role != RoleType.END_USER) {
            throw new UserUnauthorizedException("User does not have permission to perform this action");
        }

        return role;
    }

    @Transactional
    @Override
    public ObjectBoundary create(ObjectBoundary object, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.END_USER){
            throw new UserUnauthorizedException("user is not allowed to preform this action");
        }

        object.setCreatedBy(new UserIdBoundary(new UserId(userEmail, userSystemID)));
        return create(object);
    }

    @Transactional
    @Override
    public void updateObject(String systemID, String objectId, ObjectBoundary update, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.END_USER){
            throw new UserUnauthorizedException("user is not allowed to preform this action");
        }
        updateObject(systemID, objectId, update);
    }

    @Transactional(readOnly = true)
    @Override
    public Optional<ObjectBoundary> getSpecificObject(String systemID, String objectId, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.END_USER){
            return getSpecificActiveObject(systemID,objectId);
        }else{
            return getSpecificObject(systemID,objectId);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> getAllObjects(int size, int page, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.END_USER) {
            return getAllActiveObjects(page, size);
        }else{
            return getAllObjects(size, page);
        }
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> getAllActiveObjects(int page, int size) {
        return objectCrud.findAllByActiveIsTrue(
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional
    @Override
    public void deleteAllObjects(String userSystemID, String userEmail) {
    	validateAdminUser(userSystemID, userEmail);
        deleteAllObjects();
    }

    @Transactional(readOnly = true)
    public void validateAdminUser(String userSystemID, String userEmail) {
        if (userSystemID == null || userEmail == null) {
            throw new UserUnauthorizedException("User system ID and email must be provided");
        }

        UserEntity user = userCrud.findById(new UserId(userEmail, userSystemID).toString())
                .orElseThrow(() -> new UserUnauthorizedException("User not found with email: " + userEmail));

        RoleType role = user.getRole();

        if (role != RoleType.ADMIN) {
            throw new UserUnauthorizedException("User does not have permission to perform this action");
        }
    }

    @Transactional
    @Override
    public void bindObject(String parentSystemID, String parentObjectId, String childSystemID, String childObjectId, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.END_USER){
            throw new UserUnauthorizedException("user is not allowed to preform this action");
        }

        bindObject(parentSystemID, parentObjectId, childSystemID, childObjectId);
    }

    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> getChildren(String parentSystemID, String parentObjectId, int size, int page, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.END_USER){
            return getActiveChildren(parentSystemID, parentObjectId, size, page);
        }else{
            return getChildren(parentSystemID, parentObjectId, size, page);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> getParents(String childSystemID, String childObjectId, int size, int page, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.END_USER){
            return getActiveParents(childSystemID, childObjectId, size, page);
        }else{
            return getParents(childSystemID, childObjectId, size, page);
        }
    }

    //search
    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> searchByAliasWithPattern(String pattern, int size, int page, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.OPERATOR){
            return searchByAliasWithPattern(pattern, size, page);
        }else{
            return searchActiveByAliasWithPattern(pattern, size, page);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> searchByAlias(String alias, int size, int page, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.OPERATOR){
            return searchByAlias(alias, size, page);
        }else{
            return searchActiveByAlias(alias, size, page);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> searchByType(String type, int size, int page, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.OPERATOR){
            return searchByType(type, size, page);
        }else{
            return searchActiveByType(type, size, page);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> searchByStatus(String status, int size, int page, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.OPERATOR){
            return searchByStatus(status, size, page);
        }else{
            return searchActiveByStatus(status, size, page);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<ObjectBoundary> searchByTypeAndStatus(String type, String status, int size, int page, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.OPERATOR){
            return searchByTypeAndStatus(type, status, size, page);
        }else{
            return searchActiveByTypeAndStatus(type, status, size, page);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public List<ObjectBoundary> searchByTypeAndAlias(String type, String alias, int size, int page, String userSystemID, String userEmail) {
        RoleType role = validateUser(userSystemID, userEmail);

        if(role == RoleType.OPERATOR){
            return searchByTypeAndAlias(type, alias, size, page);
        }else{
            return searchActiveByTypeAndAlias(type, alias, size, page);
        }
    }

    private List<ObjectBoundary> searchActiveByTypeAndAlias(String type, String alias, int size, int page) {
        return objectCrud.findAllByTypeAndAliasAndActiveIsTrue(type, alias,
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    private List<ObjectBoundary> searchByTypeAndAlias(String type, String alias, int size, int page) {
        return objectCrud.findAllByTypeAndAlias(type, alias,
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> searchActiveByTypeAndStatus(String type, String status, int size, int page) {
        return objectCrud.findAllByTypeAndStatusAndActiveIsTrue(type, status,
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> searchByTypeAndStatus(String type, String status, int size, int page) {
        return objectCrud.findAllByTypeAndStatus(type, status,
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> searchActiveByStatus(String status, int size, int page) {
        return objectCrud.findAllByStatusAndActiveIsTrue(status,
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> searchByStatus(String status, int size, int page) {
        return objectCrud.findAllByStatus(status,
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> searchActiveByType(String type, int size, int page) {
        return objectCrud.findAllByTypeAndActiveIsTrue(type,
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> searchByType(String type, int size, int page) {
        return objectCrud.findAllByType(type,
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> searchByAlias(String alias, int size, int page) {
        return objectCrud.findAllByAlias(alias,
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> searchActiveByAlias(String alias, int size, int page) {
        return objectCrud.findAllByAliasAndActiveIsTrue(alias,
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> searchByAliasWithPattern(String pattern, int size, int page) {
        return objectCrud.findAllByAliasLike("*" + pattern + "*",
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ObjectBoundary> searchActiveByAliasWithPattern(String pattern, int size, int page) {
        return objectCrud.findAllByAliasLikeAndActiveIsTrue("*" + pattern + "*",
                        PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }
}
