package ambient_intelligence.logic;

import ambient_intelligence.objects.boundaries.ObjectBoundary;

import java.util.List;

public interface ObjectService {
    ObjectBoundary createObject(ObjectBoundary obj);
    void updateObject(String systemID, String objectId, ObjectBoundary forUpdate);
    ObjectBoundary getObject(String systemID, String objectId);
    List<ObjectBoundary> getAll();
}
