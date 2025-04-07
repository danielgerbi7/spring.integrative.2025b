package app.admin.interfaces;

import app.commands.boundaries.CommandBoundary;
import app.objects.boundaries.ObjectBoundary;

import java.util.List;
import java.util.Objects;

public interface AdminLogic {
    public void deleteAllObjects();
    public void deleteAllCommands();
    public List<CommandBoundary> getAll();
}
