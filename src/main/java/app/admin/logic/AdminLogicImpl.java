package app.admin.logic;

import app.admin.interfaces.AdminLogic;
import app.commands.interfaces.CommandCrud;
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
}
