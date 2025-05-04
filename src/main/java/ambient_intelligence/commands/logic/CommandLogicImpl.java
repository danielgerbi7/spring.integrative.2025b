package ambient_intelligence.commands.logic;

import ambient_intelligence.SystemConfig;
import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.commands.interfaces.CommandCrud;
import ambient_intelligence.data.CommandEntity;
import ambient_intelligence.logic.CommandService;
import ambient_intelligence.users.logic.UserHelper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CommandLogicImpl implements CommandService {
    private AtomicLong idGenerator;
    private CommandCrud commandCrud;
    private SystemConfig conf;

    public CommandLogicImpl(/*CommandCrud commandCrud,*/ SystemConfig conf) {
        //this.commandCrud = commandCrud;
        this.conf = conf;
        this.idGenerator = new AtomicLong(1L);
    }

    @Override
    public List<Object> invokeCommand(CommandBoundary command) {

        CommandEntity entity = command.toEntity();
        entity.getId().setCommandId(String.valueOf(idGenerator.getAndIncrement()));
        entity.getId().setSystemID(conf.getSystemId());
        entity.getTargetObject().setSystemID(conf.getSystemId());
        entity.getInvokedBy().setSystemID(conf.getSystemId());
        entity.setInvocationTimestamp(new Date());
        
        validateCommand(command);

        //commandCrud.save(entity);

        //TODO execute command
        CommandBoundary rv = new CommandBoundary(entity);
        return List.of(rv);
    }

    @Override
    public void deleteAllCommands() {
        commandCrud.deleteAll();
    }

    //todo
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
