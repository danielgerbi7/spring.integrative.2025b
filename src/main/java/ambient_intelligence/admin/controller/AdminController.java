package ambient_intelligence.admin.controller;

import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.logic.CommandService;
import ambient_intelligence.logic.ObjectService;
import ambient_intelligence.logic.UserService;
import ambient_intelligence.users.boundaries.UserBoundary;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = {"/ambient-intelligence/admin"})
public class AdminController {

    private final Log logger = LogFactory.getLog(AdminController.class);

    private UserService userService;
    private CommandService commandService;
    private ObjectService objectService;

    public AdminController(UserService userService, ObjectService objectService, CommandService commandService) {
        this.userService = userService;
        this.objectService = objectService;
        this.commandService = commandService;
    }

    @DeleteMapping(
            path = {"/users"}
    )
    public void deleteAllUsers(){
        logger.info("*** deleteAllUsers");
        userService.deleteAllUsers();
    }

    
    @DeleteMapping(
            path = {"/objects"}
    )
    public void deleteAllObject(){
        logger.info("*** deleteAllObject");
        objectService.deleteAllObjects();
    }

    @DeleteMapping(
            path = {"/commands"}
    )
    public void deleteAllCommands(){
        logger.info("*** deleteAllCommands");
        commandService.deleteAllCommands();
    }

    @GetMapping(
            path = {"/users"},
            produces = {MediaType.APPLICATION_JSON_VALUE}
    )
    public UserBoundary[] exportAllUsers() {
        logger.info("*** getAllUsers");
        return this.userService.getAllUsers().toArray(new UserBoundary[0]);
    }

    @GetMapping(
            path = {"/commands"},
            produces = {MediaType.APPLICATION_JSON_VALUE}
    )
    public CommandBoundary[] exportAllCommandsHistory() {
        logger.info("*** exportAllCommandsHistory");
        return this.commandService.getAllCommandsHistory().toArray(new CommandBoundary[0]);
    }

}
