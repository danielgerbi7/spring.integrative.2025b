package app.messages.entities;

import org.springframework.data.annotation.Id;
import org.springframework.data.keyvalue.annotation.KeySpace;

import java.util.Date;
import java.util.Map;

@KeySpace("messages")
public class MessageEntity {

	@Id private Long messageId;
	private String message;
	private NameEntity name;
	private Date created;
	private MessageType type;
	private Map<String, Object> details;

	public MessageEntity() {
	}

	public MessageEntity(String message) {
		this.message = message;
	}

	public Long getMessageId() {
		return messageId;
	}
	
	public void setMessageId(Long messageId) {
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
