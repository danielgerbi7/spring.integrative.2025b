package ambient_intelligence.logic;

import ambient_intelligence.commands.boundaries.CommandBoundary;

import java.util.List;

public interface CommandService {
    public List<Object> invokeACommand(CommandBoundary command);
}
