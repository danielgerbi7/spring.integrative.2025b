package ambient_intelligence.messages.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import java.util.Date;
import java.util.Map;

@Entity
@Table(name = "MESSAGES")
public class MessageEntity {
	@Id private String messageId;
	private String message;
	@Transient private NameEntity name;
	@Transient private Date created;
	@Transient private MessageType type;
	@Transient private Map<String, Object> details;

	public MessageEntity() {
	}

	public MessageEntity(String message) {
		this.message = message; 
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

	public NameEntity getName() {
		return name;
	}

	public void setName(NameEntity name) {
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
