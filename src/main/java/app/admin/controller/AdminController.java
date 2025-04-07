package app.admin.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = {"/ambient-intelligence/admin"})
public class AdminController {

    @DeleteMapping
    public void deleteAllUsers(){
        //TODO delete all users
    }

    @DeleteMapping
    public void deleteAllObject(){
        //TODO delete all objects
    }

    @DeleteMapping
    public void deleteAllCommands(){
        //TODO delete all commands
    }

    @GetMapping(
            path = {"/users"},
            produces = {MediaType.APPLICATION_JSON_VALUE}
    )
    public String[] exportAllUsers() {
        return new UsersBoundarie[0];
    }

    @GetMapping(
            path = {"/commands"},
            produces = {MediaType.APPLICATION_JSON_VALUE}
    )
    public String[] exportAllCommandsHistory() {
        return new CommandsBoundarie[0];
    }

}
