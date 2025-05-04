package ambient_intelligence.commands.boundaries;

import ambient_intelligence.commands.entities.CommandId;
import ambient_intelligence.data.CommandEntity;
import ambient_intelligence.objects.boundaries.UserIdBoundary;
import ambient_intelligence.objects.error.InvalidObjectException;
import ambient_intelligence.objects.logic.ObjectHelper;
import ambient_intelligence.users.entities.UserId;
import ambient_intelligence.users.logic.UserHelper;

import java.util.Date;
import java.util.Map;

public class CommandBoundary {
    private CommandId id;
    private String command;
    private TargetObjectBoundary targetObject;
    private Date invocationTimestamp;
    private UserIdBoundary invokedBy;
    private Map<String, Object> commandAttributes;

    public CommandBoundary(){
    }

    public CommandBoundary(CommandEntity entity){
        this.command = entity.getCommand();
        this.targetObject =  new TargetObjectBoundary(ObjectHelper.StringToObjectID(entity.getTargetObject()));
        this.invocationTimestamp = entity.getInvocationTimestamp();
        this.commandAttributes = entity.getCommandAttributes();

        if (entity.getId() != null) {
            String[] commandId = entity.getId().split("-");
            this.id = new CommandId(commandId[0], commandId[1]);
        }
        else {
            this.id = new CommandId(null);
        }

        if (entity.getInvokedBy() != null) {
            this.invokedBy = new UserIdBoundary(UserHelper.getUserIdFromString(entity.getInvokedBy()));
        }
        else {
            this.invokedBy = new UserIdBoundary(new UserId());
        }
    }

    public CommandId getId() {
        return id;
    }

    public void setId(CommandId id) {
        this.id = id;
    }

    public Map<String, Object> getCommandAttributes() {
        return commandAttributes;
    }

    public void setCommandAttributes(Map<String, Object> commandAttributes) {
        this.commandAttributes = commandAttributes;
    }

    public Date getInvocationTimestamp() {
        return invocationTimestamp;
    }

    public void setInvocationTimestamp(Date invocationTimestamp) {
        this.invocationTimestamp = invocationTimestamp;
    }

    public TargetObjectBoundary getTargetObject() {
        return targetObject;
    }

    public void setTargetObject(TargetObjectBoundary targetObject) {
        this.targetObject = targetObject;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public UserIdBoundary getInvokedBy() {
        return invokedBy;
    }

    public void setInvokedBy(UserIdBoundary invokedBy) {
        this.invokedBy = invokedBy;
    }

    public CommandEntity toEntity() {
        CommandEntity rv = new CommandEntity();
        rv.setCommand(this.getCommand());

        rv.setInvocationTimestamp(this.getInvocationTimestamp());
        rv.setCommandAttributes(this.getCommandAttributes());


        if (this.getId() != null) {
            String commandId = this.getId().toString();
            rv.setId(commandId);
        }
        else {
            rv.setId(" "); //ok for new commands
        }

        if (this.getTargetObject() != null && this.getTargetObject().getId() != null){
            rv.setTargetObject(this.getTargetObject().toString());
        }
        else
        {
            throw new InvalidObjectException("Target ObjectId cannot be null");
        }

        if (this.getInvokedBy() != null && this.getInvokedBy().getUserId() != null) {
            rv.setInvokedBy(this.getInvokedBy().toString());
        }
        else
        {
            throw new InvalidObjectException("Invoking user cannot be null");
        }

        return rv;
    }

    @Override
    public String toString() {
        return "{" +
                "id=" + id +
                ", command='" + command +
                ", targetObject=" + targetObject +
                ", invocationTimestamp=" + invocationTimestamp +
                ", commandAttributes=" + commandAttributes +
                '}';
    }
}
