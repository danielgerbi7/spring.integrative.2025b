package app.messages.logic;

import app.messages.interfaces.MessageCrud;
import app.messages.interfaces.MessageLogic;
import app.messages.boundaries.MessageBoundary;
import app.messages.entities.MessageEntity;
import app.messages.entities.NameEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class MessageLogicImpl implements MessageLogic {

    private AtomicLong idGenerator;
    private MessageCrud messageCrud;

    public MessageLogicImpl(MessageCrud messageCrud) {
        this.messageCrud = messageCrud;
        this.idGenerator = new AtomicLong(1L);
    }

    @Override
    public MessageBoundary createNewMessage(MessageBoundary message) {
        MessageEntity entity = message.toEntity();

        // generate unique id for the message
        entity.setMessageId(this.idGenerator.getAndIncrement());
        entity.setCreated(new Date());

        entity = this.messageCrud.save(entity);
        return new MessageBoundary(entity);
    }

    @Override
    public List<MessageBoundary> getAll() {
        Iterable<MessageEntity> it = messageCrud.findAll();

        List<MessageBoundary> rv = new ArrayList<>();
        for (MessageEntity ent : it) {
            rv.add(new MessageBoundary(ent));
        }
        return rv;
    }

    @Override
    public Optional<MessageBoundary> getSpecificMessage(String messageId) {
        Optional<MessageEntity> entity = this.messageCrud.findById(Long.parseLong(messageId));
        return entity.map(MessageBoundary::new);
    }

    @Override
    public void deleteAll() {
        this.messageCrud.deleteAll();
    }

    @Override
    public void update(String messageId, MessageBoundary forUpdate) {
        MessageEntity existing = this.messageCrud.findById(Long.parseLong(messageId))
                .orElseThrow(() -> new RuntimeException("No message to update by id: " + messageId));

        if (forUpdate.getMessageId() != null) {
            //do nothing
        }

        if (forUpdate.getCreated() != null) {
            //do nothing
        }

        if (forUpdate.getDetails() != null) {
            existing.setDetails(forUpdate.getDetails());
        }

        if (forUpdate.getMessage() != null) {
            existing.setMessage(forUpdate.getMessage());
        }

        if (forUpdate.getName() != null) {
            NameEntity name = existing.getName();

            if (name.getFirst() != null) {
                existing.getName().setFirst(name.getFirst());
            }

            if (name.getLast() != null) {
                existing.getName().setLast(name.getLast());
            }
        }

        if (forUpdate.getType() != null) {
            existing.setType(forUpdate.getType());
        }

        this.messageCrud.save(existing);
    }
}
