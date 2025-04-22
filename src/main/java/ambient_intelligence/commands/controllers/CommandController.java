package ambient_intelligence.commands.controllers;

import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.logic.CommandService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = {"/ambient-intelligence/commands"})
public class CommandController {
    private CommandService commandLogic;

    public CommandController(CommandService commandLogic) {
        this.commandLogic = commandLogic;
    }

    @PostMapping(
        consumes = {MediaType.APPLICATION_JSON_VALUE},
        produces = {MediaType.APPLICATION_JSON_VALUE})
    public Object[] invokeACommand(@RequestBody CommandBoundary command) {
        System.err.println("*** invokeACommand: " + command);
        return commandLogic.invokeACommand(command).toArray(new Object[0]);
    }
}
