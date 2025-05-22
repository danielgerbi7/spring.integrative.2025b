package ambient_intelligence.commands.logic;

import ambient_intelligence.commands.CommandConvertor;
import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.commands.entities.CommandId;
import ambient_intelligence.commands.interfaces.CommandCrud;
import ambient_intelligence.data.CommandEntity;
import ambient_intelligence.logic.CommandService;
import ambient_intelligence.logic.CommandServiceWithPagination;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.error.InvalidObjectException;
import ambient_intelligence.objects.logic.ObjectHelper;
import ambient_intelligence.users.logic.UserHelper;
import jakarta.annotation.PostConstruct;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class CommandLogicImpl implements CommandServiceWithPagination {
    private CommandCrud commandCrud;
    private String sysId;
    private CommandConvertor convertor;

    private final Log logger = LogFactory.getLog(CommandLogicImpl.class);

    public CommandLogicImpl(CommandCrud commandCrud, CommandConvertor commandConvertor) {
        this.commandCrud = commandCrud;
        this.convertor = commandConvertor;
    }

    @Value("${spring.application.name:default}")
    public void setSysId(String sysId) {
        this.sysId = sysId;
    }

    @PostConstruct
    public void init(){
        logger.info("*** CommandLogic loaded with: " + sysId);
    }

    @Transactional
    @Override
    public List<Object> invokeCommand(CommandBoundary command) {

        command.setId(new CommandId(UUID.randomUUID().toString(), sysId));
        command.getInvokedBy().getUserId().setSystemID(sysId);
        validateCommand(command);

        CommandEntity entity = convertor.toEntity(command);
        entity.setInvocationTimestamp(new Date());
        commandCrud.save(entity);

        //TODO execute command
        CommandBoundary rv = convertor.fromEntity(entity);
        return List.of(rv);
    }

    @Transactional
    @Override
    public void deleteAllCommands() {
        commandCrud.deleteAll();
    }

    @Transactional(readOnly = true)
    @Override
    @Deprecated
    public List<CommandBoundary> getAllCommandsHistory() {
        Iterable<CommandEntity> it = commandCrud.findAll();

        List<CommandBoundary> rv = new ArrayList<>();
        for (CommandEntity ent : it) {
            rv.add(convertor.fromEntity(ent));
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
        }}
        
       
        
    @Override
    @Transactional(readOnly = true)
    public List<CommandBoundary> getAllCommandsHistory(int size, int page) {
        return commandCrud
                .findAll(PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }

    


}
