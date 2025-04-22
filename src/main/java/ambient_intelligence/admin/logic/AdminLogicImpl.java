package ambient_intelligence.admin.logic;

import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.commands.interfaces.CommandCrud;
import ambient_intelligence.data.CommandEntity;
import ambient_intelligence.data.UserEntity;
import ambient_intelligence.logic.AdminService;
import ambient_intelligence.objects.interfaces.ObjectCrud;
import ambient_intelligence.users.boundaries.UserBoundary;
import ambient_intelligence.users.interfaces.UserCrud;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AdminLogicImpl implements AdminService {

    private ObjectCrud objectCrud;
    private CommandCrud commandCrud;
    private UserCrud userCurd;


    public AdminLogicImpl(/*ObjectCrud objectCrud, CommandCrud commandCrud, UserCrud userCurd*/) {
//        this.objectCrud = objectCrud;
//        this.commandCrud = commandCrud;
//        this.userCurd = userCurd;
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








