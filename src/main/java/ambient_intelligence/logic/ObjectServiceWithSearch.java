package ambient_intelligence.logic;

import ambient_intelligence.objects.boundaries.ObjectBoundary;

import java.util.List;

public interface ObjectServiceWithSearch extends ObjectServiceWithUserValidation{
    List<ObjectBoundary> searchByAliasWithPattern(String pattern, int size, int page, String userSystemID, String userEmail);
    List<ObjectBoundary> searchByAlias(String alias, int size, int page, String userSystemID, String userEmail);
    List<ObjectBoundary> searchByType(String type, int size, int page, String userSystemID, String userEmail);
    List<ObjectBoundary> searchByStatus(String status, int size, int page, String userSystemID, String userEmail);
    List<ObjectBoundary> searchByTypeAndStatus(String type, String status, int size, int page, String userSystemID, String userEmail);
    List<ObjectBoundary> searchByTypeAndAlias(String type, String status, int size, int page, String userSystemID, String userEmail);
}
