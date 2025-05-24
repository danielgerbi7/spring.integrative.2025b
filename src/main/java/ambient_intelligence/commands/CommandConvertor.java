package ambient_intelligence.commands;

import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.commands.boundaries.TargetObjectBoundary;
import ambient_intelligence.commands.entities.CommandId;
import ambient_intelligence.data.CommandEntity;
import ambient_intelligence.logic.Convertor;
import ambient_intelligence.objects.boundaries.UserIdBoundary;
import ambient_intelligence.objects.error.InvalidObjectException;
import ambient_intelligence.objects.logic.ObjectHelper;
import ambient_intelligence.users.entities.UserId;
import ambient_intelligence.users.error.UserBadRequestException;
import ambient_intelligence.users.logic.UserHelper;
import org.springframework.stereotype.Component;

import static ambient_intelligence.users.logic.UserHelper.ID_DELIM;

@Component
public class CommandConvertor implements Convertor<CommandEntity, CommandBoundary> {

    @Override
    public CommandEntity toEntity(CommandBoundary boundary) {
        CommandEntity rv = new CommandEntity();
        rv.setCommand(boundary.getCommand());

        rv.setInvocationTimestamp(boundary.getInvocationTimestamp());
        rv.setCommandAttributes(boundary.getCommandAttributes());


        if (boundary.getId() != null) {
            String commandId = boundary.getId().toString();
            rv.setId(commandId);
        }
        else {
            rv.setId(" "); //ok for new commands
        }

        if (boundary.getTargetObject() != null && boundary.getTargetObject().getId() != null){
            rv.setTargetObject(boundary.getTargetObject().toString());
        }
        else
        {
            throw new InvalidObjectException("Target ObjectId cannot be null");
        }

        if (boundary.getInvokedBy() != null && boundary.getInvokedBy().getUserId() != null) {
            rv.setInvokedBy(boundary.getInvokedBy().toString());
        }
        else
        {
            throw new UserBadRequestException("InvokedBy UserId cannot be null");
        }

        return rv;
    }

    @Override
    public CommandBoundary fromEntity(CommandEntity entity) {
        CommandBoundary boundary = new CommandBoundary();

        boundary.setCommand(entity.getCommand());
        boundary.setTargetObject(new TargetObjectBoundary(ObjectHelper.StringToObjectID(entity.getTargetObject())));
        boundary.setInvocationTimestamp(entity.getInvocationTimestamp());
        boundary.setCommandAttributes(entity.getCommandAttributes());

        if (entity.getId() != null) {
            String[] commandId = entity.getId().split(ID_DELIM);
            boundary.setId(new CommandId(commandId[0], commandId[1]));
        }
        else {
            boundary.setId(new CommandId(null));
        }

        if (entity.getInvokedBy() != null) {
            boundary.setInvokedBy(new UserIdBoundary(UserHelper.getUserIdFromString(entity.getInvokedBy())));
        }
        else {
            boundary.setInvokedBy(new UserIdBoundary(new UserId()));
        }
        return boundary;
    }
}
