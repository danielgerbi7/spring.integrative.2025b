package ambient_intelligence.commands.logic;

import ambient_intelligence.commands.CommandConvertor;
import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.commands.entities.CommandId;
import ambient_intelligence.commands.interfaces.CommandCrud;
import ambient_intelligence.data.CommandEntity;
import ambient_intelligence.data.RoleType;
import ambient_intelligence.data.UserEntity;
import ambient_intelligence.logic.CommandServiceWithUserValidation;
import ambient_intelligence.logic.ObjectService;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.entities.ObjectId;
import ambient_intelligence.objects.error.InvalidObjectException;
import ambient_intelligence.objects.error.ObjectNotFoundException;
import ambient_intelligence.objects.interfaces.ObjectCrud;
import ambient_intelligence.objects.logic.ObjectHelper;
import ambient_intelligence.patient_monitoring.AbnormalEvent;
import ambient_intelligence.patient_monitoring.BedState;
import ambient_intelligence.patient_monitoring.CommandType;
import ambient_intelligence.patient_monitoring.NurseReport;
import ambient_intelligence.users.entities.UserId;
import ambient_intelligence.users.error.UserUnauthorizedException;
import ambient_intelligence.users.interfaces.UserCrud;
import ambient_intelligence.users.logic.UserHelper;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
public class CommandLogicImpl implements CommandServiceWithUserValidation {
    private CommandCrud commandCrud;
    private UserCrud userCrud;
    private ObjectCrud objectCrud;
    private ObjectMapper jackson;

    private ObjectService objectService;


    private String sysId;
    private CommandConvertor convertor;
    private final Log logger = LogFactory.getLog(CommandLogicImpl.class);

    public CommandLogicImpl(CommandCrud commandCrud, UserCrud userCrud, ObjectCrud objectCrud, CommandConvertor commandConvertor, ObjectService objectService) {
        this.commandCrud = commandCrud;
        this.userCrud = userCrud;
        this.objectCrud = objectCrud;
        this.convertor = commandConvertor;
        this.objectService = objectService;
        this.jackson = new ObjectMapper();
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

        List<Object> rv = new ArrayList<>();

        command.setId(new CommandId(UUID.randomUUID().toString(), sysId));
        //command.getInvokedBy().getUserId().setSystemID(sysId);
        validateCommand(command);
        UserEntity user = validateUser(command.getInvokedBy().getUserId());
        validateObject(command.getTargetObject().getId());
        CommandEntity entity = convertor.toEntity(command);
        entity.setInvocationTimestamp(new Date());
        commandCrud.save(entity);

        try {
            switch (CommandType.valueOf(entity.getCommand()))
            {
                case REGISTER_CURRENT_BED_STATE:
                    registerBedState(entity.getCommandAttributes(), user);
                    break;
                case REGISTER_ABNORMAL_EVENT:
                    ObjectBoundary abnormal = registerAbnormalEvent(entity.getCommandAttributes(), user);
                    rv.add(abnormal);
                    break;
                case SUBMIT_REPORT:
                    ObjectBoundary report = submitReport(entity.getCommandAttributes(), user, entity.getTargetObject());
                    rv.add(report);
                    break;
                case GET_EVENT_HISTORY:
                    break;
                case GET_PATIENT_HISTORY:
                    break;

            }

        } catch (IllegalArgumentException e) {
            throw new ObjectNotFoundException("Command Not Found");
        }

        //for debug
        if (rv.isEmpty()) {
            CommandBoundary cmd = convertor.fromEntity(entity);
            rv.add(cmd);
        }

        return rv;
    }

    private ObjectBoundary submitReport(Map<String, Object> nurseReport, UserEntity nurse, String abnormalEvent) {
        //TODO: validate nurse

        // create nurse report object
        NurseReport report = findKeyInMap(nurseReport, "nurseReport", NurseReport.class);
        ObjectBoundary obj = objectService
                .create(new ObjectBoundary(nurse.getUsername()+"'s report", "nurse_report", report.getSeverity().name(), true,
                        UserHelper.getUserIdFromString(nurse.getUserId()), nurseReport));
        logger.info(obj);

        ObjectId event = ObjectHelper.StringToObjectID(abnormalEvent);

        // link to abnormal event
        objectService.bindObject(event.getSystemID(), event.getObjectId(), obj.getId().getSystemID(), obj.getId().getObjectId());

        return obj;
    }

    private ObjectBoundary registerAbnormalEvent(Map<String, Object> abnormalEvent, UserEntity patient) {
        AbnormalEvent event = findKeyInMap(abnormalEvent, "abnormalEvent", AbnormalEvent.class);

        ObjectBoundary obj = objectService
                .create(new ObjectBoundary(patient.getUsername()+"'s abnormal event", "abnormal_event", event.getDiagnostic(), true,
                        UserHelper.getUserIdFromString(patient.getUserId()), abnormalEvent));

        logger.info(obj);

        return obj;
    }

    @Transactional
    void registerBedState(Map<String, Object> bedState, UserEntity patient) {
        BedState state = findKeyInMap(bedState, "bedState", BedState.class);

        ObjectBoundary obj = objectService
                .create(new ObjectBoundary(patient.getUsername()+"'s bed_state", "bed_state", state.getStatus().name(), true,
                        UserHelper.getUserIdFromString(patient.getUserId()), bedState));

        logger.info(obj);
    }

    private <E> E findKeyInMap (Map<String, Object> map, String key, Class<E> type) {
        try {
            if(map.containsKey(key)){
                return this.jackson.convertValue(map.get(key), type);
            }
        } catch (ClassCastException | NullPointerException e) {
            throw new InvalidObjectException("Invalid " + key);
        }
        throw new InvalidObjectException("Missing " + key);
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
        validateAdminUser(userSystemID, userEmail);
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
    public UserEntity validateUser(UserId userId) {
        if (userId.getSystemID() == null || userId.getEmail() == null) {
            throw new UserUnauthorizedException("User system ID and email must be provided");
        }

        UserEntity user = userCrud.findById(userId.toString())
                .orElseThrow(() -> new UserUnauthorizedException("User not found with email: " + userId.getEmail()));

        RoleType role = user.getRole();

        if (role != RoleType.END_USER) {
            throw new UserUnauthorizedException("User does not have permission to perform this action");
        }

        return user;
    }

    @Transactional(readOnly = true)
    public void validateAdminUser(String userSystemID, String userEmail) {
        if (userSystemID == null || userEmail == null) {
            throw new UserUnauthorizedException("User system ID and email must be provided");
        }

        UserEntity user = userCrud.findById(new UserId(userEmail, userSystemID).toString())
                .orElseThrow(() -> new UserUnauthorizedException("User not found with email: " + userEmail));

        RoleType role = user.getRole();

        if (role != RoleType.ADMIN) {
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
        validateAdminUser(userSystemID, userEmail);
        return getAllCommandsHistory(size, page);
    }
}
