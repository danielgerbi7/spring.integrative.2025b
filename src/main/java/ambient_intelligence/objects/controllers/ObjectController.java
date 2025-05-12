package ambient_intelligence.objects.controllers;

import ambient_intelligence.logic.ObjectServiceWithPagination;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.error.ObjectNotFoundException;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = {"/ambient-intelligence/objects"})
public class ObjectController {
    private ObjectServiceWithPagination objectLogic;

    public ObjectController(ObjectServiceWithPagination objectLogic) {
        this.objectLogic = objectLogic;
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public ObjectBoundary createObject(@RequestBody ObjectBoundary obj) {
        System.err.println("**** create object " + obj);
        return objectLogic.create(obj);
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
        return objectLogic.getSpecificObject(systemID, objectId)
                .orElseThrow(() -> new ObjectNotFoundException("Could not find object by id: " + objectId));
    }

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE})
    public ObjectBoundary[] getAllObject(@RequestParam(name = "size", required = false, defaultValue = "15") int size, @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        System.err.println("**** getAllObject ");
        return objectLogic.getAllObjects(size, page).toArray(new ObjectBoundary[0]);
    }

}
