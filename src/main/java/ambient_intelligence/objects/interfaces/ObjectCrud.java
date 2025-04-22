package ambient_intelligence.objects.interfaces;

import ambient_intelligence.data.ObjectEntity;
import ambient_intelligence.objects.entities.ObjectId;
import org.springframework.data.repository.CrudRepository;

public interface ObjectCrud extends CrudRepository<ObjectEntity, ObjectId> {

}
