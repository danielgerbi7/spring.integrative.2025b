package ambient_intelligence.messages.controllers;

import ambient_intelligence.messages.AfekaMessageNotFoundException;
import ambient_intelligence.messages.boundaries.MessageBoundary;
import ambient_intelligence.messages.interfaces.MessageLogic;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = {"/messages"})
public class EnhancedMessageController {
	private MessageLogic messageLogic;

	public EnhancedMessageController(MessageLogic messageLogic) {
		this.messageLogic = messageLogic;
	}

	@PostMapping(
		consumes = {MediaType.APPLICATION_JSON_VALUE},
		produces = {MediaType.APPLICATION_JSON_VALUE})
	public MessageBoundary createNewMessage(@RequestBody MessageBoundary message) {
		System.err.println("*** createNewMessage: " + message);
		
		// TODO store message in the next phase of work
		message = this.messageLogic.createNewMessage(message);
		return message;
	}
	
	@GetMapping(
		produces = {MediaType.APPLICATION_JSON_VALUE})
	public MessageBoundary[] getAllMessagesFromDatabase() {


		System.err.println("*** getAllMessagesFromDatabase");
		MessageBoundary[] rv = messageLogic.getAll().toArray(new MessageBoundary[0]);
//		List<MessageBoundary> list = new ArrayList<>();
//		list.add(new MessageBoundary("message #1"));
//		list.add(new MessageBoundary("message #2"));
//		list.add(new MessageBoundary("last message"));
		
		return rv;
	}

	@GetMapping(
		path = {"/{messageId}"},
		produces = {MediaType.APPLICATION_JSON_VALUE})
	public MessageBoundary getSpecificMessage(@PathVariable("messageId") String messageId) {
		System.err.println("*** getSpecificMessage: " + messageId);

		MessageBoundary rv = messageLogic.getSpecificMessage(messageId)
				.orElseThrow(() -> new AfekaMessageNotFoundException("Could not find message by id: " + messageId));
//		MessageBoundary rv = new MessageBoundary("message #1");
//		rv.setMessageId(messageId);
		return rv;
	}

	@DeleteMapping()
	public void deleteAllMessages() {
		System.err.println("*** deleteAllMessages");
		this.messageLogic.deleteAll();
	}

	@PutMapping(
		path = {"/{messageId}"},
		consumes = {MediaType.APPLICATION_JSON_VALUE})
	public void updateSpecificMessage(@PathVariable("messageId") String messageId, @RequestBody MessageBoundary forUpdate) {
		System.err.println("*** updateSpecificMessage: " + messageId + ", " + forUpdate);
		this.messageLogic.update(messageId, forUpdate);
	}
}






