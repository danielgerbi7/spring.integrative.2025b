package app.commands.boundaries;

import app.commands.entities.CommandEntity;
import app.commands.entities.CommandId;
import app.commands.entities.UserId;
import app.messages.boundaries.NameBoundary;
import app.messages.entities.MessageEntity;
import app.messages.entities.NameEntity;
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

    public CommandBoundary(CommandEntity entity){
        this.command = entity.getCommand();
        this.targetObject = entity.getTargetObject();
        this.invocationTimestamp = entity.getInvocationTimestamp();
        this.commandAttributes = entity.getCommandAttributes();

        if (entity.getId() != null) {
            this.id = new CommandId(
                    entity.getId().getCommandId()
            );
        }
        else {
            this.id = new CommandId(null);
        }

        if (entity.getInvokedBy() != null) {
            this.invokedBy = new UserId(
                    entity.getInvokedBy().getEmail()
            );
        }
        else {
            this.invokedBy = new UserId(null);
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

    public CommandEntity toEntity() {
        CommandEntity rv = new CommandEntity();
        rv.setCommand(this.getCommand());
        rv.setTargetObject(this.getTargetObject());
        rv.setInvocationTimestamp(this.getInvocationTimestamp());
        rv.setCommandAttributes(this.getCommandAttributes());

        if (this.getId() != null) {
            rv.setId(new CommandId(
                    this.getId().getCommandId()
            ));
        }
        else {
            rv.setId(new CommandId(null));
        }

        if (this.getInvokedBy() != null) {
            rv.setInvokedBy(new UserId(
                    this.getInvokedBy().getEmail()
            ));
        }
        else {
            rv.setInvokedBy(new UserId(null));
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
