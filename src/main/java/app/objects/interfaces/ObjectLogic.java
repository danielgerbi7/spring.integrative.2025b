package app.objects.interfaces;

import app.commands.boundaries.CommandBoundary;
import app.objects.boundaries.ObjectBoundary;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface ObjectLogic {
    public ObjectBoundary createObject(ObjectBoundary obj);
}
