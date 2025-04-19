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
import app.users.boundaries.UserBoundary;
import app.users.entities.UserEntity;
import app.users.interfaces.UserCrud;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminLogicImpl implements AdminLogic {

    private ObjectCrud objectCrud;
    private CommandCrud commandCrud;
    private UserCrud userCurd;


    public AdminLogicImpl(ObjectCrud objectCrud, CommandCrud commandCrud, UserCrud userCurd) {
        this.objectCrud = objectCrud;
        this.commandCrud = commandCrud;
        this.userCurd = userCurd;
    }


    @Override
    public void deleteAllObjects() {
        objectCrud.deleteAll();
    }

    public void deleteAllCommands() {
        commandCrud.deleteAll();
    }

    public void deleteAllUsers() {
        userCurd.deleteAll();
    }


    public List<CommandBoundary> getAllCommand() {
        Iterable<CommandEntity> it = commandCrud.findAll();

        List<CommandBoundary> rv = new ArrayList<>();
        for (CommandEntity ent : it) {
            rv.add(new CommandBoundary(ent));
        }
        return rv;
    }
    public List<UserBoundary> getAllUsers() {
        Iterable<UserEntity> it = userCurd.findAll();

        List<UserBoundary> rv = new ArrayList<>();
        for (UserEntity ent : it) {
            rv.add(new UserBoundary(ent));
        }
        return rv;
    }

}








