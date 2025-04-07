package app.messages.boundaries;

import app.messages.entities.MessageEntity;
import app.messages.entities.MessageType;
import app.messages.entities.NameEntity;
import java.util.Date;
import java.util.Map;

/*
{
  "messageId":"1",
  "message":"hello",
  "name":{
    "first":"Jane",
    "last":"Smith"
  },
  "created":"2025-03-30T15:42:50.123+02:00",
  "type":"STANDARD",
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
		this.message = message;
	}

	public MessageBoundary(MessageEntity entity){
		if (entity.getMessageId() != null) {
			this.messageId = entity.getMessageId().toString();
		}
		else {
			this.messageId = null;
		}

		this.message = entity.getMessage();

		if (entity.getName() != null) {
			this.name = new NameBoundary(
					entity.getName().getFirst(),
					entity.getName().getLast()
			);
		}
		else {
			this.name = new NameBoundary(null, null);
		}

		this.created = entity.getCreated();
		this.type = entity.getType();
		this.details = entity.getDetails();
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

	public MessageEntity toEntity() {
		MessageEntity rv = new MessageEntity();
		rv.setMessageId(
				Long.parseLong(this.getMessageId())
		);
		rv.setMessage(this.getMessage());

		if (this.getName() != null) {
			rv.setName(new NameEntity(
					this.getName().getFirst(),
					this.getName().getLast()
			));
		}
		else {
			rv.setName(new NameEntity(null, null));
		}
		rv.setCreated(this.getCreated());
		rv.setType(this.getType());
		rv.setDetails(this.getDetails());
		return rv;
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
