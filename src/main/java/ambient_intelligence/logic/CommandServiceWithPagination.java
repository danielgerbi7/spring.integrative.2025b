
package ambient_intelligence.logic;

import java.util.List;


import ambient_intelligence.commands.boundaries.CommandBoundary;

public interface CommandServiceWithPagination extends CommandService {
	List<CommandBoundary> getAllCommandsHistory(int size, int page);
	
}
