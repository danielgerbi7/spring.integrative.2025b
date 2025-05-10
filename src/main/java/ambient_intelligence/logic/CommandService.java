package ambient_intelligence.logic;

import ambient_intelligence.commands.boundaries.CommandBoundary;

import java.util.List;

public interface CommandService {
    List<Object> invokeCommand(CommandBoundary command);
    void deleteAllCommands();
    List<CommandBoundary> getAllCommandsHistory();
}
