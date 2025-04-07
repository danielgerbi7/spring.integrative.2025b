package app.objects.interfaces;

import app.objects.boundaries.ObjectBoundary;

import java.util.List;

public interface ObjectLogic {
    ObjectBoundary createObject(ObjectBoundary obj);
    void updateObject(String systemID, String objectId, ObjectBoundary forUpdate);
    ObjectBoundary getObject(String systemID, String objectId);
    List<ObjectBoundary> getAll();
}
