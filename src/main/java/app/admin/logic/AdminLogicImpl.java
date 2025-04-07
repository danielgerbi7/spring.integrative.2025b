package app.admin.logic;

import app.admin.interfaces.AdminLogic;
import app.commands.boundaries.CommandBoundary;
import app.commands.entities.CommandEntity;
import app.commands.interfaces.CommandCrud;
import app.messages.boundaries.MessageBoundary;
import app.messages.entities.MessageEntity;
import app.objects.boundaries.ObjectBoundary;
import app.objects.entities.ObjectEntity;
import app.objects.interfaces.ObjectCrud;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminLogicImpl implements AdminLogic {

    private ObjectCrud objectCrud;
    private CommandCrud commandCrud;

    public AdminLogicImpl(ObjectCrud objectCrud, CommandCrud commandCrud) {
        this.objectCrud = objectCrud;
        this.commandCrud = commandCrud;
    }


    @Override
    public void deleteAllObjects() {
        objectCrud.deleteAll();
    }

    public void deleteAllCommands() {
        commandCrud.deleteAll();
    }

    public List<CommandBoundary> getAll() {
        Iterable<CommandEntity> it = commandCrud.findAll();

        List<CommandBoundary> rv = new ArrayList<>();
        for (CommandEntity ent : it) {
            rv.add(new CommandBoundary(ent));
        }
        return rv;
    }

}








