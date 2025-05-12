package ambient_intelligence.objects.controllers;

import ambient_intelligence.logic.ObjectService;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.boundaries.ObjectChildBoundary;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = { "/ambient-intelligence/objects" })
public class ObjectRelationsController {

    private ObjectService service;
    public ObjectRelationsController(ObjectService objectService){
        this.service = objectService;
    }
    private final Log logger = LogFactory.getLog(ObjectRelationsController.class);

    @PutMapping(path = "/{parentSystemID}/{parentObjectId}/children",
    consumes = {MediaType.APPLICATION_JSON_VALUE})
    private void bindObject(@PathVariable("parentSystemID") String parentSystemID, @PathVariable("parentObjectId") String parentObjectId, @RequestBody ObjectChildBoundary child){
        logger.info("*** bindObject " + parentSystemID + ", " + parentObjectId + ", " + child);
        service.bindObject(parentSystemID, parentObjectId, child.getChildId().getSystemID(), child.getChildId().getObjectId());
    }

    @GetMapping(path = "/{parentSystemID}/{parentObjectId}/children",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ObjectBoundary[] getChildren(@PathVariable("parentSystemID") String parentSystemID, @PathVariable("parentObjectId") String parentObjectId){
        logger.info("*** getChildren " + parentSystemID + ", " + parentObjectId);
        return service.getChildren(parentSystemID, parentObjectId).toArray(new ObjectBoundary[0]);
    }

    @GetMapping(path = "/{childSystemID}/{childObjectId}/parents",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ObjectBoundary[] getParents(@PathVariable("childSystemID") String childSystemID, @PathVariable("childObjectId") String childObjectId){
        logger.info("*** getParents " + childSystemID + ", " + childObjectId);
        return service.getParents(childSystemID, childObjectId).toArray(new ObjectBoundary[0]);
    }
}
