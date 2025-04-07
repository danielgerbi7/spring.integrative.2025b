package app.commands.controllers;

import app.commands.boundaries.CommandBoundary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
@RequestMapping(path = {"/ambient-intelligence/commands"})
public class CommandController {

    @Value("${spring.application.name}")
    private String systemID;

    @PostMapping(
        consumes = {MediaType.APPLICATION_JSON_VALUE},
        produces = {MediaType.APPLICATION_JSON_VALUE})
    public Object[] invokeACommand(@RequestBody CommandBoundary command) {
        System.err.println("*** invokeACommand: " + command);

        // TODO stub invoker add logic
        command.getId().setSystemID(systemID);
        command.getTargetObject().setSystemID(systemID);
        command.getInvokedBy().setSystemID(systemID);
        command.setInvocationTimestamp(new Date());

        return new Object[]{command};
    }
}
