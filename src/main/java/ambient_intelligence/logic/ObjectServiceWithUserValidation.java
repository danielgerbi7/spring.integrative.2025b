package ambient_intelligence.logic;

import ambient_intelligence.objects.boundaries.ObjectBoundary;


import java.util.List;
import java.util.Optional;

public interface ObjectServiceWithUserValidation extends ObjectServiceWithPagination{
    ObjectBoundary create(ObjectBoundary object, String userSystemID, String userEmail);
    void updateObject(String systemID, String objectId, ObjectBoundary update, String userSystemID, String userEmail);
    Optional<ObjectBoundary> getSpecificObject(String systemID, String objectId, String userSystemID, String userEmail);
    List<ObjectBoundary> getAllObjects(int size, int page, String userSystemID, String userEmail);
    void deleteAllObjects(String userSystemID, String userEmail);

    //bind
    void bindObject(String parentSystemID, String parentObjectId, String childSystemID, String childObjectId, String userSystemID, String userEmail);
    List<ObjectBoundary> getChildren(String parentSystemID, String parentObjectId,int size, int page, String userSystemID, String userEmail);
    List<ObjectBoundary> getParents(String childSystemID, String childObjectId,int size, int page, String userSystemID, String userEmail);
}
