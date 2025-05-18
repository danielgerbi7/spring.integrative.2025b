package ambient_intelligence.objects.controllers;

import ambient_intelligence.logic.ObjectServiceWithUserValidation;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.error.ObjectNotFoundException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = {"/ambient-intelligence/objects"})
public class ObjectController {
    private ObjectServiceWithUserValidation objectLogic;
    private final Log logger = LogFactory.getLog(ObjectController.class);

    public ObjectController(ObjectServiceWithUserValidation objectLogic) {
        this.objectLogic = objectLogic;
    }

    @PostMapping(
            consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public ObjectBoundary createObject(@RequestBody ObjectBoundary obj, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail) {
        logger.info("**** create object " + obj);
        return objectLogic.create(obj, userSystemID, userEmail);
    }

    @PutMapping(path = "/{systemID}/{objectId}",
            consumes = {MediaType.APPLICATION_JSON_VALUE})
    public void updateObject(@PathVariable("systemID") String systemID, @PathVariable("objectId") String objectId, @RequestBody ObjectBoundary forUpdate, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail) {
        logger.info("**** updateObject " + systemID + objectId + forUpdate);
        objectLogic.updateObject(systemID, objectId, forUpdate, userSystemID, userEmail);
    }

    @GetMapping(path = "/{systemID}/{objectId}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    public ObjectBoundary retrieveObject(@PathVariable("systemID") String systemID, @PathVariable("objectId") String objectId, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail) {
        logger.info("**** retrieveObject " + systemID + ", "+ objectId);
        return objectLogic.getSpecificObject(systemID, objectId, userSystemID, userEmail)
                .orElseThrow(() -> new ObjectNotFoundException("Could not find object by id: " + objectId));
    }

    @GetMapping(produces = {MediaType.APPLICATION_JSON_VALUE})
    public ObjectBoundary[] getAllObject(@RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail, @RequestParam(name = "size", required = false, defaultValue = "15") int size, @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        logger.info("**** getAllObject ");
        return objectLogic.getAllObjects(size, page, userSystemID, userEmail).toArray(new ObjectBoundary[0]);
    }

}
