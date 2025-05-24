package ambient_intelligence.objects.logic;

import ambient_intelligence.objects.entities.ObjectId;

import static ambient_intelligence.users.logic.UserHelper.ID_DELIM;

public class ObjectHelper {

    public static ObjectId StringToObjectID(String id){
        String[] objectId = id.split(ID_DELIM);
        if(objectId.length >= 2)
            return new ObjectId(objectId[0], objectId[1]);
        return new ObjectId(null);
    }

    public static boolean isValidObject(ObjectId id) {
        return id.getObjectId() != null && id.getSystemID() != null & !id.getObjectId().isEmpty() && !id.getSystemID().isEmpty();
    }
}
