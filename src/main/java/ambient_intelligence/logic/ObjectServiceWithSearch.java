package ambient_intelligence.logic;

import ambient_intelligence.objects.boundaries.ObjectBoundary;

import java.util.List;

public interface ObjectServiceWithSearch extends ObjectServiceWithUserValidation{
    public List<ObjectBoundary> searchByAliasWithPattern(String pattern, int size, int page, String userSystemID, String userEmail);

}
