package ambient_intelligence.commands.logic;

import ambient_intelligence.SystemConfig;
import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.commands.entities.CommandId;
import ambient_intelligence.commands.interfaces.CommandCrud;
import ambient_intelligence.data.CommandEntity;
import ambient_intelligence.data.IdGeneratorEntity;
import ambient_intelligence.logic.CommandService;
import ambient_intelligence.messages.interfaces.IdGeneratorEntityCrud;
import ambient_intelligence.users.logic.UserHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class CommandLogicImpl implements CommandService {
    private CommandCrud commandCrud;
    private IdGeneratorEntityCrud idGenerator;
    private SystemConfig conf;

    public CommandLogicImpl(CommandCrud commandCrud, IdGeneratorEntityCrud idGenerator, SystemConfig conf) {
        this.commandCrud = commandCrud;
        this.idGenerator = idGenerator;
        this.conf = conf;
    }
    @Transactional
    @Override
    public List<Object> invokeCommand(CommandBoundary command) {

        IdGeneratorEntity idEntity =
                this.idGenerator.save(new IdGeneratorEntity());
        command.setId(new CommandId(idEntity.getId().toString(), conf.getSystemId()));
        this.idGenerator.delete(idEntity);
        
        CommandEntity entity = command.toEntity();
//        entity.setId(idEntity.getId().toString());

        entity.getTargetObject().setSystemID(conf.getSystemId());
        entity.getInvokedBy().setSystemID(conf.getSystemId());
        entity.setInvocationTimestamp(new Date());

        validateCommand(command);

        commandCrud.save(entity);

        CommandBoundary rv = new CommandBoundary(entity);
        return List.of(rv);
    }

    @Transactional
    @Override
    public void deleteAllCommands() {
        commandCrud.deleteAll();
    }

    @Transactional(readOnly = true)
    @Override
    public List<CommandBoundary> getAllCommandsHistory() {
        Iterable<CommandEntity> entities = commandCrud.findAll();
        List<CommandBoundary> history = new ArrayList<>();

        for (CommandEntity entity : entities) {
            history.add(new CommandBoundary(entity));
        }

        return history;
    }

    private void validateCommand(CommandBoundary command) {

        if (command.getInvokedBy() == null) {
            throw new RuntimeException("Invoking user cannot be null");
        }

        if (command.getCommand() == null) {
            throw new RuntimeException("Must have a command");
        }

        if (!UserHelper.isEmailValid(command.getInvokedBy())) {
            throw new RuntimeException("User should have a valid email");
        }

        if (command.getTargetObject() == null) {
            throw new RuntimeException("Target object cannot be null");
        }

        if (command.getTargetObject().getObjectId() == null) {
            throw new RuntimeException("Object id cannot be null");
        }


    }
}
