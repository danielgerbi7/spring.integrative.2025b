package app.messages.interfaces;

import app.messages.boundaries.MessageBoundary;

import java.util.List;
import java.util.Optional;

public interface MessageLogic {
    public MessageBoundary createNewMessage(MessageBoundary message);

    public List<MessageBoundary> getAll();

    public Optional<MessageBoundary> getSpecificMessage(String messageId);

    public void deleteAll();

    void update(String messageId, MessageBoundary forUpdate);
}
