package ambient_intelligence.logic;

import ambient_intelligence.commands.boundaries.CommandBoundary;

import java.util.List;

public interface CommandServiceWithUserValidation extends CommandServiceWithPagination {
	void deleteAllCommands(String userSystemID, String userEmail);
	List<CommandBoundary> getAllCommandsHistory(int size, int page,String userSystemID, String userEmail);
}
