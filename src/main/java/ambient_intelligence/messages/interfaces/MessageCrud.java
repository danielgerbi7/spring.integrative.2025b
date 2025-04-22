package ambient_intelligence.messages.interfaces;

import ambient_intelligence.messages.entities.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageCrud extends JpaRepository<MessageEntity, String>{

}
