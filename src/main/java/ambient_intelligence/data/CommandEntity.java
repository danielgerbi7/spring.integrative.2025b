package ambient_intelligence.data;

import ambient_intelligence.commands.entities.CommandId;
import ambient_intelligence.objects.entities.ObjectId;
import ambient_intelligence.users.entities.UserId;
import org.springframework.data.annotation.Id;
import org.springframework.data.keyvalue.annotation.KeySpace;

import java.util.Date;
import java.util.Map;

@KeySpace("commands")
public class CommandEntity {
    @Id private CommandId id;
    private String command;
    private ObjectId targetObject;
    private Date invocationTimestamp;
    private UserId invokedBy;
    private Map<String, Object> commandAttributes;

    public CommandEntity() {
    }

    public CommandId getId() {
        return id;
    }

    public void setId(CommandId id) {
        this.id = id;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public ObjectId getTargetObject() {
        return targetObject;
    }

    public void setTargetObject(ObjectId targetObject) {
        this.targetObject = targetObject;
    }

    public Date getInvocationTimestamp() {
        return invocationTimestamp;
    }

    public void setInvocationTimestamp(Date invocationTimestamp) {
        this.invocationTimestamp = invocationTimestamp;
    }

    public UserId getInvokedBy() {
        return invokedBy;
    }

    public void setInvokedBy(UserId invokedBy) {
        this.invokedBy = invokedBy;
    }

    public Map<String, Object> getCommandAttributes() {
        return commandAttributes;
    }

    public void setCommandAttributes(Map<String, Object> commandAttributes) {
        this.commandAttributes = commandAttributes;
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
