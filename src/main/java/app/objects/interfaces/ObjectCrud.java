package app.objects.interfaces;

import app.objects.entities.ObjectEntity;
import app.objects.entities.ObjectId;
import org.springframework.data.repository.CrudRepository;

public interface ObjectCrud extends CrudRepository<ObjectEntity, ObjectId> {

}
