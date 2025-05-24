package ambient_intelligence.logic;

import ambient_intelligence.objects.boundaries.ObjectBoundary;

import java.util.List;
import java.util.Optional;

public interface ObjectService {
    ObjectBoundary create(ObjectBoundary object);
    void updateObject(String systemID, String objectId, ObjectBoundary update);
    Optional<ObjectBoundary> getSpecificObject(String systemID, String objectId);
    @Deprecated
    List<ObjectBoundary> getAllObjects();
    void deleteAllObjects();

    //bind
    void bindObject(String parentSystemID, String parentObjectId, String childSystemID, String childObjectId);
    @Deprecated
    List<ObjectBoundary> getChildren(String parentSystemID, String parentObjectId);
    @Deprecated
    List<ObjectBoundary> getParents(String childSystemID, String childObjectId);
	
}
