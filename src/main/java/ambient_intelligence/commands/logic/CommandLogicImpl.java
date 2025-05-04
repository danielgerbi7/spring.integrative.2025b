package ambient_intelligence.commands.logic;

import ambient_intelligence.SystemConfig;
import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.commands.entities.CommandId;
import ambient_intelligence.commands.interfaces.CommandCrud;
import ambient_intelligence.data.CommandEntity;
import ambient_intelligence.data.IdGeneratorEntity;
import ambient_intelligence.logic.CommandService;
import ambient_intelligence.messages.interfaces.IdGeneratorEntityCrud;
import ambient_intelligence.objects.error.InvalidObjectException;
import ambient_intelligence.objects.logic.ObjectHelper;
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
        command.getInvokedBy().getUserId().setSystemID(conf.getSystemId());
        this.idGenerator.delete(idEntity);
        validateCommand(command);

        CommandEntity entity = command.toEntity();
        entity.setInvocationTimestamp(new Date());
        commandCrud.save(entity);

        //TODO execute command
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
        Iterable<CommandEntity> it = commandCrud.findAll();

        List<CommandBoundary> rv = new ArrayList<>();
        for (CommandEntity ent : it) {
            rv.add(new CommandBoundary(ent));
        }
        return rv;
    }

    private void validateCommand(CommandBoundary command) {

        if (command.getCommand() == null) {
            throw new InvalidObjectException("Must have a command");
        }

        if (command.getInvokedBy() == null || command.getInvokedBy().getUserId() == null) {
            throw new InvalidObjectException("Invoking user cannot be null");
        }
        else if (!UserHelper.isEmailValid(command.getInvokedBy().getUserId())) {
            throw new InvalidObjectException("User should have a valid email");
        }

        if (command.getTargetObject() == null || command.getTargetObject().getId() == null) {
            throw new InvalidObjectException("Target object cannot be null");
        }
        else if (!ObjectHelper.isValidObject(command.getTargetObject().getId()))
        {
            throw new InvalidObjectException("Object id and System Id cannot be null");
        }
    }
}
