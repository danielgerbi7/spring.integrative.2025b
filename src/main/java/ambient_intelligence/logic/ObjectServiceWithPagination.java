package ambient_intelligence.logic;

import ambient_intelligence.objects.boundaries.ObjectBoundary;

import java.util.List;

public interface ObjectServiceWithPagination extends ObjectService{
    List<ObjectBoundary> getAllObjects(int size, int page);
    List<ObjectBoundary> getChildren(String parentSystemID, String parentObjectId,int size, int page);
    List<ObjectBoundary> getParents(String childSystemID, String childObjectId,int size, int page);

}
