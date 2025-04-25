package ambient_intelligence.users.controllers;


import ambient_intelligence.logic.UserService;
import ambient_intelligence.users.error.UserNotExistsException;
import ambient_intelligence.users.boundaries.UserBoundary;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(path = {"/ambient-intelligence/users"})
public class UserController {
    private UserService userLogic;

    public UserController(UserService userLogic) {
        this.userLogic = userLogic;
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public UserBoundary createNewUser(@RequestBody UserBoundary user) {
        System.err.println("*** createNewUser" + user);
        return userLogic.createUser(user);
    }

    @GetMapping(path = "login/{systemID}/{userEmail}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public UserBoundary retrieveUser(@PathVariable("systemID") String systemID, @PathVariable("userEmail") String userEmail) {
        System.err.println("**** retrieveUser " + systemID + ", "+ userEmail);


        return userLogic.login(systemID, userEmail).orElseThrow(()
                -> new UserNotExistsException("Could not find object by email/systemID: " + userEmail + "/" + systemID));
    }

    @PutMapping(path = "/{systemID}/{userEmail}",
            consumes = {MediaType.APPLICATION_JSON_VALUE})
    public void updateObject(@PathVariable("systemID") String systemID, @PathVariable("userEmail") String userEmail, @RequestBody UserBoundary forUpdate) {
        System.err.println("**** updateObject " + systemID + userEmail+ forUpdate);
        userLogic.updateUser(systemID, userEmail, forUpdate);
    }


}
