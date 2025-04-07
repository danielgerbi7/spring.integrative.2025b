package app.admin.controller;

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

    @DeleteMapping(
            path = {"/users"}
    )
    public void deleteAllUsers(){
        //TODO delete all users
    }

    @DeleteMapping(
            path = {"/objects"}
    )
    public void deleteAllObject(){
        //TODO delete all objects
    }

    @DeleteMapping(
            path = {"/commands"}
    )
    public void deleteAllCommands(){
        //TODO delete all commands
    }

    @GetMapping(
            path = {"/users"},
            produces = {MediaType.APPLICATION_JSON_VALUE}
    )
    public UserBoundary[] exportAllUsers() {
        return new UserBoundary[0];
    }

    @GetMapping(
            path = {"/commands"},
            produces = {MediaType.APPLICATION_JSON_VALUE}
    )
    public CommandBoundary[] exportAllCommandsHistory() {
        return new CommandBoundary[0];
    }

}
