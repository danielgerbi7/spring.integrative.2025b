package ambient_intelligence.users.controllers;


import ambient_intelligence.logic.UserService;
import ambient_intelligence.users.boundaries.NewUserBoundary;
import ambient_intelligence.users.boundaries.UserBoundary;
import ambient_intelligence.users.error.UserUnauthorizedException;
import ambient_intelligence.users.logic.UserConverter;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(path = {"/ambient-intelligence/users"})
public class UserController {
    private UserService userLogic;
    private final Log logger = LogFactory.getLog(UserController.class);
    private UserConverter userConverter;

    public UserController(UserService userLogic, UserConverter userConverter) {
        this.userLogic = userLogic;
        this.userConverter = userConverter;
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public UserBoundary createNewUser(@RequestBody NewUserBoundary user) {
        logger.info("*** createNewUser" + user);
        return userLogic.createUser(userConverter.fromNewUserBoundary(user));
    }

    @GetMapping(path = "login/{systemID}/{userEmail}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public UserBoundary retrieveUser(@PathVariable("systemID") String systemID, @PathVariable("userEmail") String userEmail) {
        logger.info("**** retrieveUser " + systemID + ", "+ userEmail);


        return userLogic.login(systemID, userEmail).orElseThrow(()
                -> new UserUnauthorizedException("Could not find object by email/systemID: " + userEmail + "/" + systemID));
    }

    @PutMapping(path = "/{systemID}/{userEmail}",
            consumes = {MediaType.APPLICATION_JSON_VALUE})
    public void updateObject(@PathVariable("systemID") String systemID, @PathVariable("userEmail") String userEmail, @RequestBody UserBoundary forUpdate) {
        logger.info("**** updateObject " + systemID + userEmail + forUpdate);
        userLogic.updateUser(systemID, userEmail, forUpdate);
    }


}
