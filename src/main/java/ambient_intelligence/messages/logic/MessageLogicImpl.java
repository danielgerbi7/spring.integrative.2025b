package ambient_intelligence.messages.logic;

import ambient_intelligence.messages.boundaries.MessageBoundary;
import ambient_intelligence.messages.entities.IdGeneratorEntity;
import ambient_intelligence.messages.entities.MessageEntity;
import ambient_intelligence.messages.entities.NameEntity;
import ambient_intelligence.messages.interfaces.IdGeneratorEntityCrud;
import ambient_intelligence.messages.interfaces.MessageCrud;
import ambient_intelligence.messages.interfaces.MessageLogic;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class MessageLogicImpl implements MessageLogic {
	private IdGeneratorEntityCrud idGenerator;
	private MessageCrud messageCrud;
	
	public MessageLogicImpl(
			MessageCrud messageCrud,
			IdGeneratorEntityCrud idGenerator) {
		this.messageCrud = messageCrud;
		this.idGenerator = idGenerator;
	}
	
	@Override
	@Transactional(readOnly = false)
	public MessageBoundary createNewMessage(MessageBoundary message) {
		// generate unique new id for message
		IdGeneratorEntity idEntity =
				this.idGenerator.save(new IdGeneratorEntity());
		message.setMessageId("" + idEntity.getId());
		this.idGenerator.delete(idEntity);
		
		MessageEntity entity = message.toEntity();
		
		entity.setCreated(new Date());
		
		entity = this.messageCrud
			.save(entity);
		
		return new MessageBoundary(entity);
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<MessageBoundary> getAll() {
		Iterable<MessageEntity> it =		
			this.messageCrud
			.findAll();
		
		List<MessageBoundary> rv = new ArrayList<>();
		
		for (MessageEntity ent : it) {
			rv.add(new MessageBoundary(ent));
		}
		
		return rv;
	}
	
	@Override
	@Transactional(readOnly = true)
	public Optional<MessageBoundary> getSpecificMessage(String messageId) {
		Optional<MessageEntity> entity = this.messageCrud
			.findById(
					messageId);
		return entity
			.map(MessageBoundary::new);
	}

	@Override
	@Transactional(readOnly = false)
	public void deleteAll() {
		this.messageCrud
			.deleteAll();		
	}
	
	@Override
	@Transactional(readOnly = false)
	public void update(String messageId, MessageBoundary boundaryForUpdate) {
		MessageEntity existing = this.messageCrud
			.findById(messageId)
			.orElseThrow(()->new RuntimeException("no message to update by id: " + messageId));
		
		if (boundaryForUpdate.getMessageId() != null) {
			// do nothing
		}
		
		if (boundaryForUpdate.getCreated() != null) {
			// do nothing
		}
		
		if (boundaryForUpdate.getMessage() != null) {
			existing.setMessage(boundaryForUpdate.getMessage());
		}
		
		if (boundaryForUpdate.getName() != null) {
			NameEntity nameEntity = existing.getName();
			
			if (boundaryForUpdate.getName().getFirst() != null) {
				nameEntity.setFirst(boundaryForUpdate.getName().getFirst());
			}
			
			if (boundaryForUpdate.getName().getLast() != null) {
				nameEntity.setLast(boundaryForUpdate.getName().getLast());
			}

			existing.setName(nameEntity);
		}
		
		if (boundaryForUpdate.getType() != null) {
			existing.setType(boundaryForUpdate.getType());
		}

		if (boundaryForUpdate.getDetails() != null) {
			existing.setDetails(boundaryForUpdate.getDetails());
		}
		
		this.messageCrud
			.save(existing);
	}
}


