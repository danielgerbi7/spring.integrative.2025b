package app.commands.logic;

import app.commands.boundaries.CommandBoundary;
import app.commands.entities.CommandEntity;
import app.commands.interfaces.CommandCrud;
import app.commands.interfaces.CommandLogic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CommandLogicImpl implements CommandLogic {
    private AtomicLong idGenerator;
    private CommandCrud commandCrud;

    @Value("${spring.application.name}")
    private String systemID;

    public CommandLogicImpl(CommandCrud commandCrud) {
        this.commandCrud = commandCrud;
        this.idGenerator = new AtomicLong(1L);
    }

    @Override
    public List<Object> invokeACommand(CommandBoundary command) {

        CommandEntity entity = command.toEntity();
        entity.getId().setCommandId(String.valueOf(idGenerator.getAndIncrement()));
        entity.getId().setSystemID(systemID);
        entity.getTargetObject().setSystemID(systemID);
        entity.getInvokedBy().setSystemID(systemID);
        entity.setInvocationTimestamp(new Date());

        commandCrud.save(entity);

        //TODO execute command
        CommandBoundary rv = new CommandBoundary(entity);
        rv.getId().setSystemID(systemID);
        rv.getTargetObject().setSystemID(systemID);
        rv.getInvokedBy().setSystemID(systemID);
        return List.of(rv);
    }
}
