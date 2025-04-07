package app.objects.interfaces;

import app.commands.boundaries.CommandBoundary;
import app.objects.boundaries.ObjectBoundary;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface ObjectLogic {
    ObjectBoundary createObject(ObjectBoundary obj);
    void updateObject(String systemID, String objectId, ObjectBoundary forUpdate);
    ObjectBoundary getObject(String systemID, String objectId);
    List<ObjectBoundary> getAll();
}
