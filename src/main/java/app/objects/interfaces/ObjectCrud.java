package app.objects.interfaces;

import app.commands.entities.CommandEntity;
import app.objects.entities.ObjectEntity;
import org.springframework.data.repository.CrudRepository;

public interface ObjectCrud extends CrudRepository<ObjectEntity, Long> {

}
