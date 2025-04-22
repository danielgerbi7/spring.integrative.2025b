package ambient_intelligence.logic;

import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.users.boundaries.UserBoundary;

import java.util.List;

public interface AdminService {
    public void deleteAllObjects();
    public void deleteAllCommands();
    public void deleteAllUsers();
    public List<CommandBoundary> getAllCommand();
    public List<UserBoundary> getAllUsers();
}
