package ambient_intelligence.objects.controllers;

import ambient_intelligence.logic.ObjectServiceWithSearch;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = {"/ambient-intelligence/objects/search"})
public class ObjectSearchController {

    private ObjectServiceWithSearch service;

    public ObjectSearchController(ObjectServiceWithSearch objectService) {
        this.service = objectService;
    }

    private final Log logger = LogFactory.getLog(ObjectSearchController.class);

    @GetMapping(path = "/byAliasPattern/{pattern}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ObjectBoundary[] getAliasByPattern(@PathVariable("pattern") String pattern, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail, @RequestParam(name = "size", required = false, defaultValue = "15") int size, @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        logger.info("*** getAliasByPattern " + pattern + ", " + userSystemID + ", " + userEmail + ", " + size + ", " + page);
        return service.searchByAliasWithPattern(pattern,size, page, userSystemID, userEmail).toArray(new ObjectBoundary[0]);
    }


}
