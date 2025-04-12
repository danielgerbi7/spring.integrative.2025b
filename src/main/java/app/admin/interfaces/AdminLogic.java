package app.admin.interfaces;

import app.commands.boundaries.CommandBoundary;
import app.objects.boundaries.ObjectBoundary;
import app.users.boundaries.UserBoundary;

import java.util.List;
import java.util.Objects;

public interface AdminLogic {
    public void deleteAllObjects();
    public void deleteAllCommands();
    public void deleteAllUsers();
    public List<CommandBoundary> getAllCommand();
    public List<UserBoundary> getAllUsers();
}
