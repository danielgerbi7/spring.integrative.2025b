package app.messages.interfaces;

import app.messages.entities.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageCrud extends JpaRepository<MessageEntity, String>{

}
