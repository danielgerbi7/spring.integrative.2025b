package ambient_intelligence.commands.boundaries;

import ambient_intelligence.commands.entities.CommandId;
import ambient_intelligence.objects.boundaries.UserIdBoundary;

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

    public CommandBoundary(String command, UserIdBoundary invokedBy, TargetObjectBoundary targetObject, Map<String, Object> commandAttributes) {
        this.commandAttributes = commandAttributes;
        this.invokedBy = invokedBy;
        this.command = command;
        this.targetObject = targetObject;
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


    @Override
    public String toString() {
        return "{" +
                "id=" + id +
                ", command='" + command +
                ", targetObject=" + targetObject +
                ", invokedBy=" + invokedBy +
                ", invocationTimestamp=" + invocationTimestamp +
                ", commandAttributes=" + commandAttributes +
                '}';
    }
}
