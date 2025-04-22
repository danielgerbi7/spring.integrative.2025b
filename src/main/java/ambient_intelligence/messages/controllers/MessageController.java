package ambient_intelligence.messages.controllers;

import ambient_intelligence.messages.boundaries.MessageBoundary;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = {"/hello"})
public class MessageController {
	@GetMapping(
		produces = {MediaType.APPLICATION_JSON_VALUE})
	public MessageBoundary hello () {
		return new MessageBoundary("Hello World!");
	}
}
