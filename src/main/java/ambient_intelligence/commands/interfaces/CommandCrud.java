package ambient_intelligence.commands.interfaces;

import ambient_intelligence.commands.entities.CommandId;
import ambient_intelligence.data.CommandEntity;
import org.springframework.data.repository.CrudRepository;

public interface CommandCrud extends CrudRepository<CommandEntity, CommandId> {

}
