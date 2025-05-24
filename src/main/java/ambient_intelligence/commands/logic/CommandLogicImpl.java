package ambient_intelligence.commands.logic;

import ambient_intelligence.commands.CommandConvertor;

import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.commands.entities.CommandId;
import ambient_intelligence.commands.interfaces.CommandCrud;
import ambient_intelligence.data.CommandEntity;
import ambient_intelligence.data.RoleType;
import ambient_intelligence.data.UserEntity;
import ambient_intelligence.logic.CommandServiceWithPagination;
import ambient_intelligence.logic.CommandServiceWithSearch;
import ambient_intelligence.objects.entities.ObjectId;
import ambient_intelligence.objects.error.InvalidObjectException;
import ambient_intelligence.objects.error.ObjectNotFoundException;
import ambient_intelligence.objects.interfaces.ObjectCrud;
import ambient_intelligence.objects.logic.ObjectHelper;
import ambient_intelligence.objects.logic.ObjectLogicImpl;
import ambient_intelligence.users.entities.UserId;
import ambient_intelligence.users.error.UserUnauthorizedException;
import ambient_intelligence.users.interfaces.UserCrud;
import ambient_intelligence.users.logic.UserHelper;
import jakarta.annotation.PostConstruct;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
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
public class CommandLogicImpl implements CommandServiceWithSearch {
    private CommandCrud commandCrud;
    private UserCrud userCrud;
    private ObjectCrud objectCrud;
    private String sysId;
    private CommandConvertor convertor;
    @Autowired
    private ObjectLogicImpl objectLogic;
    private final Log logger = LogFactory.getLog(CommandLogicImpl.class);

    public CommandLogicImpl(CommandCrud commandCrud, UserCrud userCrud, ObjectCrud objectCrud, CommandConvertor commandConvertor) {
        this.commandCrud = commandCrud;
        this.userCrud = userCrud;
        this.objectCrud = objectCrud;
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
        //command.getInvokedBy().getUserId().setSystemID(sysId);
        validateCommand(command);
        validateUser(command.getInvokedBy().getUserId());
        validateObject(command.getTargetObject().getId());
        CommandEntity entity = convertor.toEntity(command);
        entity.setInvocationTimestamp(new Date());
        commandCrud.save(entity);

        //TODO execute command
        CommandBoundary rv = convertor.fromEntity(entity);
        return List.of(rv);
    }

    @Transactional(readOnly = true)
    public void validateObject(ObjectId id) {
        objectCrud.findById(id.toString())
                .orElseThrow(() ->
                        new ObjectNotFoundException("No object to update with the id: " + id));
    }
    
    @Transactional
    @Override
    public void deleteAllCommands() {
    	commandCrud.deleteAll();
    }

    @Transactional
    @Override
    public void deleteAllCommands(String userSystemID, String userEmail) {
        RoleType role = objectLogic.validateUser(userSystemID, userEmail);
        if (role != RoleType.ADMIN) {
            throw new UserUnauthorizedException("Only ADMIN can delete all commands");
        }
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

    @Transactional(readOnly = true)
    public void validateUser(UserId userId) {
        if (userId.getSystemID() == null || userId.getEmail() == null) {
            throw new UserUnauthorizedException("User system ID and email must be provided");
        }

        UserEntity user = userCrud.findById(userId.toString())
                .orElseThrow(() -> new UserUnauthorizedException("User not found with email: " + userId.getEmail()));

        RoleType role = user.getRole();

        if (role != RoleType.END_USER) {
            throw new UserUnauthorizedException("User does not have permission to perform this action");
        }
    }

    private void validateCommand(CommandBoundary command) {

        if (command.getCommand() == null || command.getCommand().isEmpty()) {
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

    @Override
    @Transactional(readOnly = true)
    public List<CommandBoundary> getAllCommandsHistory(int size, int page) {
        return commandCrud
                .findAll(PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                .stream()
                .map(convertor::fromEntity)
                .toList();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<CommandBoundary> getAllCommandsHistory(int size, int page, String userSystemID, String userEmail) {
        RoleType role = objectLogic.validateUser(userSystemID, userEmail);

        if (role == RoleType.ADMIN) {
            return getAllCommandsHistory(size, page);  
        } else {
            return getAllCommandsForNonAdmin(size, page);
        }
    }
        
        @Override
        @Transactional(readOnly = true)
        public List<CommandBoundary> getAllCommandsForNonAdmin(int size, int page) {
            return commandCrud.findAllByRoleNot(
                    RoleType.ADMIN,
                    PageRequest.of(page, size, Sort.Direction.DESC, "id"))
                    .stream()
                    .map(convertor::fromEntity)
                    .toList();
        }
   
}
