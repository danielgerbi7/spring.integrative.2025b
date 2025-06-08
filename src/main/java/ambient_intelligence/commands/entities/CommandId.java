package ambient_intelligence.commands.entities;

import java.util.Objects;

import static ambient_intelligence.users.logic.UserHelper.ID_DELIM;

public class CommandId {
    private String commandId;

    private String systemID;

    public CommandId(){}

    public CommandId(String commandId) {
        this.commandId = commandId;
    }

    public CommandId(String systemID, String commandId) {
        this.systemID = systemID;
        this.commandId = commandId;
    }

    public String getCommandId() {
        return commandId;
    }

    public void setCommandId(String CommandId) {
        this.commandId = CommandId;
    }

    public String getSystemID() {
        return systemID;
    }

    public void setSystemID(String systemID) {
        this.systemID = systemID;
    }

    @Override
    public String toString() {
        return commandId+ID_DELIM+systemID;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CommandId other)) return false;
        return Objects.equals(commandId, other.commandId) && Objects.equals(systemID, other.systemID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(commandId, systemID);
    }
}
