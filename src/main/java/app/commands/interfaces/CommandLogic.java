package app.commands.interfaces;

import app.commands.boundaries.CommandBoundary;
import app.messages.boundaries.MessageBoundary;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

public interface CommandLogic {
    public List<Object> invokeACommand(CommandBoundary command);
}
