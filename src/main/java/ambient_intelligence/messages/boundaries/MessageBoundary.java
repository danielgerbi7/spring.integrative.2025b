package ambient_intelligence.messages.boundaries;

import ambient_intelligence.messages.entities.MessageEntity;
import ambient_intelligence.messages.entities.MessageType;
import ambient_intelligence.messages.entities.NameEntity;

import java.util.Date;
import java.util.Map;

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

	public MessageBoundary(String message, NameBoundary name) {
		this.message = message;
		this.name = name;
	}

	public MessageBoundary(MessageEntity entity) {
		if (entity.getMessageId() != null) {
			this.messageId = entity.getMessageId();
		}else {
			this.messageId = null;
		}
		
		this.message = entity.getMessage();
		
		if (entity.getName() != null) {
			this.name = new NameBoundary(
					entity.getName().getFirst(), 
					entity.getName().getLast());
		}else {
			this.name = null;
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
		
		if (this.getMessageId() != null) {
		  rv.setMessageId(
				this.getMessageId());
		}else {
			rv.setMessageId(null);
		}
		if (this.getName() != null) {
			rv.setName(new NameEntity(
				this.getName().getFirst(), 
				this.getName().getLast()));
		}else {
			rv.setName(new NameEntity(null, null));
		}
		rv.setType(this.getType());
		rv.setMessage(this.getMessage());
		rv.setCreated(this.getCreated());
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
