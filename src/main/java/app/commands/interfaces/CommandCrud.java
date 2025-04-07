package app.commands.interfaces;

import app.commands.entities.CommandEntity;
import app.messages.entities.MessageEntity;
import org.springframework.data.repository.CrudRepository;

public interface CommandCrud extends CrudRepository<CommandEntity, Long> {

}
