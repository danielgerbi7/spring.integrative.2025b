package app.commands.boundaries;

import app.commands.entities.CommandId;
import app.commands.entities.UserId;
import app.objects.entities.ObjectId;

import java.util.Date;
import java.util.Map;

public class CommandBoundary {
    private CommandId id;
    private String command;
    private ObjectId targetObject;
    private Date invocationTimestamp;
    private UserId invokedBy;
    private Map<String, Object> commandAttributes;

    public CommandBoundary(){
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

    public ObjectId getTargetObject() {
        return targetObject;
    }

    public void setTargetObject(ObjectId targetObject) {
        this.targetObject = targetObject;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public UserId getInvokedBy() {
        return invokedBy;
    }

    public void setInvokedBy(UserId invokedBy) {
        this.invokedBy = invokedBy;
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
