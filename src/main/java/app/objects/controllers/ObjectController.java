package app.objects.controllers;

import app.objects.boundaries.ObjectBoundary;
import app.objects.entities.ObjectType;
import app.objects.interfaces.ObjectLogic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping(path = {"/ambient-intelligence/objects"})
public class ObjectController {
    private ObjectLogic objectLogic;

    @Value("${spring.application.name}")
    private String systemID;

    public ObjectController(ObjectLogic objectLogic) {
        this.objectLogic = objectLogic;
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public ObjectBoundary createObject(@RequestBody ObjectBoundary obj) {
        System.err.println("**** create object " + obj);
        return objectLogic.createObject(obj);
    }

    @PutMapping(path = "/{systemID}/{objectId}",
            consumes = {MediaType.APPLICATION_JSON_VALUE})
    public void updateObject(@PathVariable("systemID") String systemID, @PathVariable("objectId") String objectId, @RequestBody ObjectBoundary forUpdate) {
        System.err.println("**** updateObject " + systemID + objectId + forUpdate);
        objectLogic.updateObject(systemID, objectId, forUpdate);
    }

    @GetMapping(path = "/{systemID}/{objectId}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public ObjectBoundary retrieveObject(@PathVariable("systemID") String systemID, @PathVariable("objectId") String objectId) {
        System.err.println("**** retrieveObject " + systemID + ", "+ objectId);
        return objectLogic.getObject(systemID, objectId);
    }

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE})
    public ObjectBoundary[] getAllObject() {
        System.err.println("**** getAllObject ");
        return objectLogic.getAll().toArray(new ObjectBoundary[0]);
    }

}
