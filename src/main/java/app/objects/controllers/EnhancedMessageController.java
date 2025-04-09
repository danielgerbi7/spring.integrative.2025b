package app.objects.controllers;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import app.objects.boundaries.MessageBoundary;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = {"/messages"})
public class EnhancedMessageController {

	@PostMapping(
		consumes = {MediaType.APPLICATION_JSON_VALUE},
		produces = {MediaType.APPLICATION_JSON_VALUE})
	public MessageBoundary createNewMessage(@RequestBody MessageBoundary message) {
		System.err.println("*** " + message);
		
		// TODO store message in the next phase of work
		
		// stubbing message id
		message.setMessageId("1");
		message.setCreated(new Date());
		return message;
	}
	
	@GetMapping(
		produces = {MediaType.APPLICATION_JSON_VALUE})
	public MessageBoundary[] getAllMessagesFromDatabase() {
		List<MessageBoundary> list = new ArrayList<>();
		list.add(new MessageBoundary("message #1"));
		list.add(new MessageBoundary("message #2"));
		list.add(new MessageBoundary("last message"));
		
		return list.toArray(new MessageBoundary[0]);
	}

}






