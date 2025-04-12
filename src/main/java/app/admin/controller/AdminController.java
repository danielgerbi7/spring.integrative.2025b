package app.admin.controller;

import app.admin.interfaces.AdminLogic;
import app.commands.boundaries.CommandBoundary;
import app.users.boundaries.UserBoundary;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = {"/ambient-intelligence/admin"})
public class AdminController {

    public AdminLogic adminLogic;

    public AdminController(AdminLogic adminLogic) {
        this.adminLogic = adminLogic;
    }

    @DeleteMapping(
            path = {"/users"}
    )
    public void deleteAllUsers(){
       adminLogic.deleteAllUsers();
    }

    @DeleteMapping(
            path = {"/objects"}
    )
    public void deleteAllObject(){
        adminLogic.deleteAllObjects();
    }

    @DeleteMapping(
            path = {"/commands"}
    )
    public void deleteAllCommands(){
        adminLogic.deleteAllCommands();
    }

    @GetMapping(
            path = {"/users"},
            produces = {MediaType.APPLICATION_JSON_VALUE}
    )
    public UserBoundary[] exportAllUsers() {
        return this.adminLogic.getAllUsers().toArray(new UserBoundary[0]);
    }

    @GetMapping(
            path = {"/commands"},
            produces = {MediaType.APPLICATION_JSON_VALUE}
    )
    public CommandBoundary[] exportAllCommandsHistory() {
        return this.adminLogic.getAllCommand().toArray(new CommandBoundary[0]);
    }

}
