package ambient_intelligence.logic;

import java.util.List;

import ambient_intelligence.commands.boundaries.CommandBoundary;

public interface CommandServiceWithSearch extends CommandServiceWithPagination {
	void deleteAllCommands(String userSystemID, String userEmail);
	List<CommandBoundary> getAllCommandsHistory(int size, int page,String userSystemID, String userEmail);
	List<CommandBoundary> getAllCommandsForNonAdmin(int size, int page);
}
