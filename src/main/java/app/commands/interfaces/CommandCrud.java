package app.commands.interfaces;

import app.commands.entities.CommandEntity;
import app.commands.entities.CommandId;
import org.springframework.data.repository.CrudRepository;

public interface CommandCrud extends CrudRepository<CommandEntity, CommandId> {

}
