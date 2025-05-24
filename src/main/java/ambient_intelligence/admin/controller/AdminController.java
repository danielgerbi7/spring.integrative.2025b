package ambient_intelligence.admin.controller;

import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.logic.CommandServiceWithUserValidation;
import ambient_intelligence.logic.ObjectServiceWithUserValidation;
import ambient_intelligence.logic.UserServiceWithUserValidation;
import ambient_intelligence.users.boundaries.UserBoundary;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = {"/ambient-intelligence/admin"})
public class AdminController {

    private final Log logger = LogFactory.getLog(AdminController.class);
    private CommandServiceWithUserValidation commandService;
    private UserServiceWithUserValidation userService;
    private ObjectServiceWithUserValidation objectService;

    public AdminController(UserServiceWithUserValidation userService, ObjectServiceWithUserValidation objectService, CommandServiceWithUserValidation commandService) {
        this.userService = userService;
        this.objectService = objectService;
        this.commandService = commandService;
    }

   
    @DeleteMapping
    (path = "/users")
    public void deleteAllUsers(@RequestParam("userSystemID") String userSystemID,
                               @RequestParam("userEmail") String userEmail) {
        logger.info("*** deleteAllUsers");
        userService.deleteAllUsers(userSystemID, userEmail);
    }      
   
    @DeleteMapping
    (path = "/objects")
    public void deleteAllObjects(@RequestParam("userSystemID") String userSystemID,
                                 @RequestParam("userEmail") String userEmail) {
        logger.info("*** deleteAllObjects");
        objectService.deleteAllObjects(userSystemID, userEmail);
    }

    @DeleteMapping
    (path = "/commands")
    public void deleteAllCommands(@RequestParam("userSystemID") String userSystemID,
                                  @RequestParam("userEmail") String userEmail) {
        logger.info("*** deleteAllCommands");
        commandService.deleteAllCommands(userSystemID, userEmail);
    }


    @GetMapping(
            path = {"/users"},
            produces = {MediaType.APPLICATION_JSON_VALUE}
    )
    public UserBoundary[] exportAllUsers(
    		@RequestParam(name = "userSystemID") String userSystemID,
            @RequestParam(name = "userEmail") String userEmail,
    		@RequestParam(name="page" , required = false, defaultValue ="0") int page,
    		@RequestParam(name="size" , required = false, defaultValue ="10") int size) {
        logger.info("*** getAllUsers");
        return this.userService.getAllUsers(size, page, userSystemID, userEmail).toArray(new UserBoundary[0]);
    }

    @GetMapping(
            path = {"/commands"},
            produces = {MediaType.APPLICATION_JSON_VALUE}
    )
    public CommandBoundary[] exportAllCommandsHistory(
    		@RequestParam(name = "userSystemID") String userSystemID,
            @RequestParam(name = "userEmail") String userEmail,
    		@RequestParam(name="page" , required = false, defaultValue ="0") int page,
    		@RequestParam(name="size" , required = false, defaultValue ="10") int size) {
        logger.info("*** exportAllCommandsHistory");
        return this.commandService.getAllCommandsHistory(size, page, userSystemID, userEmail).toArray(new CommandBoundary[0]);
    

}
}
