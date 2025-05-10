package ambient_intelligence.objects.logic;

import ambient_intelligence.objects.entities.ObjectId;

public class ObjectHelper {

    public static ObjectId StringToObjectID(String id){
        String[] objectId = id.split("-");
        if(objectId.length >= 2)
            return new ObjectId(objectId[0], objectId[1]);
        return new ObjectId(null);
    }

    public static boolean isValidObject(ObjectId id) {
        return id.getObjectId() != null && id.getSystemID() != null;
    }
}
