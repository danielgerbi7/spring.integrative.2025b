package app.objects.boundaries;

import app.objects.entities.MessageType;

import java.util.Collections;
import java.util.Date;
import java.util.Map;

/*
{
  "message":"hello",
  "name":{
    "first":"Jane",
    "last":"Smith"
  },
  "created":"2025-03-30T15:42:50.123+02:00",
  "details":{}  
}
 */
public class MessageBoundary {
	private String messageId;
	private String message;
	private NameBoundary name;
	private Date created;
	private MessageType type;
	private Map<String, Object> details;

	public MessageBoundary() {
	}

	public MessageBoundary(String message) {
		this(message, new NameBoundary("Jane", "Doe"));
		this.messageId = null;
		this.created = new Date();
		this.type = MessageType.STANDARD;
		this.details = Collections.singletonMap("important", false);
	}

	public MessageBoundary(String message, NameBoundary name) {
		this.message = message;
		this.name = name;
	}

	public String getMessageId() {
		return messageId;
	}
	
	public void setMessageId(String messageId) {
		this.messageId = messageId;
	}
		
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public NameBoundary getName() {
		return name;
	}

	public void setName(NameBoundary name) {
		this.name = name;
	}

	public Date getCreated() {
		return created;
	}

	public void setCreated(Date created) {
		this.created = created;
	}
	
	public MessageType getType() {
		return type;
	}
	
	public void setType(MessageType type) {
		this.type = type;
	}

	public Map<String, Object> getDetails() {
		return details;
	}

	public void setDetails(Map<String, Object> details) {
		this.details = details;
	}

	@Override
	public String toString() {
		return "{" 
			+ "messageId:" + messageId
			+ ", message:" + message 
			+ ", name:" + name 
			+ ", created:" + created
			+ ", type:" + type
			+ ", details:" + details
			+ "}";
	}

}
