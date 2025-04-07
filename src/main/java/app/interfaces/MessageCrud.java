package app.interfaces;

import app.objects.entities.MessageEntity;
import org.springframework.data.repository.CrudRepository;

public interface MessageCrud extends CrudRepository<MessageEntity, Long> {

}
