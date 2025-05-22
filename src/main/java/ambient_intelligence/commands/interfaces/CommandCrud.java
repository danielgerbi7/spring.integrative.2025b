package ambient_intelligence.commands.interfaces;

import ambient_intelligence.data.CommandEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CommandCrud extends MongoRepository<CommandEntity, String> {

}



