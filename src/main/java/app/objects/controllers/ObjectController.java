package app.objects.controllers;

import app.objects.boundaries.ObjectBoundary;
import app.objects.entities.ObjectType;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@RestController
@RequestMapping(path = {"/ambient-intelligence/objects"})
public class ObjectController {

    @Value("${spring.application.name}")
    private String systemID;

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public ObjectBoundary createObject(@RequestBody ObjectBoundary obj) {
        //TODO create an object
        obj.setCreationTimestamp(new Date());
        obj.getId().setSystemID(systemID);
        obj.getCreatedBy().setSystemID(systemID);
        return obj;
    }

    @PutMapping(path = "/{systemID}/{objectId}",
            consumes = {MediaType.APPLICATION_JSON_VALUE})
    public void updateObject(@PathVariable("systemID") String systemID, @PathVariable("objectId") String objectId, @RequestBody ObjectBoundary obj) {
        System.err.println("**** updateObject " + systemID + objectId + obj);
    }

    @GetMapping(path = "/{systemID}/{objectId}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public ObjectBoundary retrieveObject(@PathVariable("systemID") String systemID, @PathVariable("objectId") String objectId) {
        System.err.println("**** retrieveObject " + systemID + objectId);

        return new ObjectBoundary();
    }

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE})
    public ObjectBoundary[] getAllObject() {
        System.err.println("**** getAllObject ");
        return new ObjectBoundary[0];
    }

}
