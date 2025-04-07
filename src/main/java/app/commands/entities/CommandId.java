package app.commands.entities;

import org.springframework.beans.factory.annotation.Value;

public class CommandId {
    private String commandId;

    @Value("${spring.application.name}")
    private String systemID;

    public CommandId(String commandId) {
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
}
