package app.users.controllers;


import app.users.entities.UserId;
import app.users.interfaces.UserLogic;
import app.users.boundaries.UserBoundary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping(path = {"/ambient-intelligence/users"})
public class UserController {
    private UserLogic userLogic;

    @Value("${spring.application.name}")
    private String systemID;

    public UserController(UserLogic userLogic) {
        this.userLogic = userLogic;
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public UserBoundary createNewUser(@RequestBody UserBoundary user) {
        System.err.println("*** " + user);
        user.setUserID(new UserId(user.getUserID().getEmail()));
        user.setRole(user.getRole());
        user.setAvatar(user.getAvatar());
        user.setUsername(user.getUsername());
        return user;
    }

    @GetMapping(path = "login/{systemID}/{userEmail}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public UserBoundary retrieveUser(@PathVariable("systemID") String systemID, @PathVariable("userEmail") String userEmail) {
        System.err.println("**** retrieveUser " + systemID + ", "+ userEmail);
        return userLogic.getUser(systemID, userEmail);
    }

    @PutMapping(path = "/{systemID}/{userEmail}",
            consumes = {MediaType.APPLICATION_JSON_VALUE})
    public void updateObject(@PathVariable("systemID") String systemID, @PathVariable("userEmail") String userEmail, @RequestBody UserBoundary forUpdate) {
        System.err.println("**** updateObject " + systemID + userEmail+ forUpdate);
        userLogic.updateObject(systemID, userEmail, forUpdate);
    }


}
