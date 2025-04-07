package app.objects.logic;

import app.objects.boundaries.ObjectBoundary;
import app.objects.entities.ObjectEntity;
import app.objects.interfaces.ObjectCrud;
import app.objects.interfaces.ObjectLogic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ObjectLogicImpl implements ObjectLogic {
    private AtomicLong idGenerator;
    private ObjectCrud objectCrud;

    @Value("${spring.application.name}")
    private String systemID;

    public ObjectLogicImpl(ObjectCrud objectCrud) {
        this.objectCrud = objectCrud;
        this.idGenerator = new AtomicLong(1L);
    }

    @Override
    public ObjectBoundary createObject(ObjectBoundary obj) {

        ObjectEntity entity = obj.toEntity();
        entity.getId().setSystemID(systemID);
        entity.getCreatedBy().setSystemID(systemID);
        entity.setCreationTimestamp(new Date());
        entity.getId().setObjectId(String.valueOf(idGenerator.getAndIncrement()));

        objectCrud.save(entity);

        return new ObjectBoundary(entity);
    }
}
