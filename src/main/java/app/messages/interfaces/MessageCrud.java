package app.messages.interfaces;

import app.messages.entities.MessageEntity;
import org.springframework.data.repository.CrudRepository;

public interface MessageCrud extends CrudRepository<MessageEntity, Long> {

}
