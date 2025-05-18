package ambient_intelligence.objects.controllers;

import ambient_intelligence.logic.ObjectServiceWithUserValidation;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.boundaries.ObjectChildBoundary;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = {"/ambient-intelligence/objects"})
public class ObjectRelationsController {

    private ObjectServiceWithUserValidation service;

    public ObjectRelationsController(ObjectServiceWithUserValidation objectService) {
        this.service = objectService;
    }

    private final Log logger = LogFactory.getLog(ObjectRelationsController.class);

    @PutMapping(path = "/{parentSystemID}/{parentObjectId}/children",
            consumes = {MediaType.APPLICATION_JSON_VALUE})
    private void bindObject(@PathVariable("parentSystemID") String parentSystemID, @PathVariable("parentObjectId") String parentObjectId, @RequestBody ObjectChildBoundary child, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail) {
        logger.info("*** bindObject " + parentSystemID + ", " + parentObjectId + ", " + child);
        service.bindObject(parentSystemID, parentObjectId, child.getChildId().getSystemID(), child.getChildId().getObjectId(), userSystemID, userEmail);
    }

    @GetMapping(path = "/{parentSystemID}/{parentObjectId}/children",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ObjectBoundary[] getChildren(@PathVariable("parentSystemID") String parentSystemID, @PathVariable("parentObjectId") String parentObjectId, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail, @RequestParam(name = "size", required = false, defaultValue = "15") int size, @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        logger.info("*** getChildren " + parentSystemID + ", " + parentObjectId);
        return service.getChildren(parentSystemID, parentObjectId, size, page, userSystemID, userEmail).toArray(new ObjectBoundary[0]);
    }

    @GetMapping(path = "/{childSystemID}/{childObjectId}/parents",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ObjectBoundary[] getParents(@PathVariable("childSystemID") String childSystemID, @PathVariable("childObjectId") String childObjectId, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail , @RequestParam(name = "size", required = false, defaultValue = "15") int size, @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        logger.info("*** getParents " + childSystemID + ", " + childObjectId);
        return service.getParents(childSystemID, childObjectId, size, page, userSystemID, userEmail).toArray(new ObjectBoundary[0]);
    }
}
