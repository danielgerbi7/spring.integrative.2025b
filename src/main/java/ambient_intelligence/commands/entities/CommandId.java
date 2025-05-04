package ambient_intelligence.commands.entities;

import org.springframework.beans.factory.annotation.Value;

import java.util.Objects;

public class CommandId {
    private String commandId;

    @Value("${spring.application.name}")
    private String systemID;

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
        return "{" +
                "CommandId='" + commandId +
                ", systemID='" + systemID +
                '}';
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
