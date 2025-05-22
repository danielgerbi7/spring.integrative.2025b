package ambient_intelligence.admin.controller;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ambient_intelligence.logic.CommandServiceWithPagination;
import ambient_intelligence.logic.UserServiceWithPagination;
import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.logic.CommandService;
import ambient_intelligence.logic.ObjectService;
import ambient_intelligence.logic.UserService;
import ambient_intelligence.users.boundaries.UserBoundary;

@RestController
@RequestMapping(path = {"/ambient-intelligence/admin"})
public class AdminController {

    private final Log logger = LogFactory.getLog(AdminController.class);
    private CommandServiceWithPagination  commandService;
    private UserServiceWithPagination userService;
    //private UserService userService;
   // private CommandService commandService;
    private ObjectService objectService;

    public AdminController(UserServiceWithPagination userService, ObjectService objectService, CommandServiceWithPagination commandService) {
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
    public UserBoundary[] exportAllUsers(
    		@RequestParam(name="page" , required = false, defaultValue ="0") int page,
    		@RequestParam(name="size" , required = false, defaultValue ="10") int size) {
        logger.info("*** getAllUsers");
        return this.userService.getAllUsers(size, page).toArray(new UserBoundary[0]);
    }

    @GetMapping(
            path = {"/commands"},
            produces = {MediaType.APPLICATION_JSON_VALUE}
    )
    public CommandBoundary[] exportAllCommandsHistory(
    		@RequestParam(name="page" , required = false, defaultValue ="0") int page,
    		@RequestParam(name="size" , required = false, defaultValue ="10") int size) {
        logger.info("*** exportAllCommandsHistory");
        return this.commandService.getAllCommandsHistory(size, page).toArray(new CommandBoundary[0]);
    

}
}
