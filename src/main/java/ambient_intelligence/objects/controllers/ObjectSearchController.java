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

    @GetMapping(path = "/byAlias/{alias}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ObjectBoundary[] getByAlias(@PathVariable("alias") String alias, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail, @RequestParam(name = "size", required = false, defaultValue = "15") int size, @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        logger.info("*** getByAlias " + alias + ", " + userSystemID + ", " + userEmail + ", " + size + ", " + page);
        return service.searchByAlias(alias, size, page, userSystemID, userEmail).toArray(new ObjectBoundary[0]);
    }

    @GetMapping(path = "/byAliasPattern/{pattern}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ObjectBoundary[] getByAliasWithPattern(@PathVariable("pattern") String pattern, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail, @RequestParam(name = "size", required = false, defaultValue = "15") int size, @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        logger.info("*** getAliasByPattern " + pattern + ", " + userSystemID + ", " + userEmail + ", " + size + ", " + page);
        return service.searchByAliasWithPattern(pattern,size, page, userSystemID, userEmail).toArray(new ObjectBoundary[0]);
    }

    @GetMapping(path = "/byType/{type}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ObjectBoundary[] getByType(@PathVariable("type") String type, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail, @RequestParam(name = "size", required = false, defaultValue = "15") int size, @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        logger.info("*** getByType " + type + ", " + userSystemID + ", " + userEmail + ", " + size + ", " + page);
        return service.searchByType(type, size, page, userSystemID, userEmail).toArray(new ObjectBoundary[0]);
    }

    @GetMapping(path = "/byStatus/{status}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ObjectBoundary[] getByStatus(@PathVariable("status") String status, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail, @RequestParam(name = "size", required = false, defaultValue = "15") int size, @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        logger.info("*** getByStatus " + status + ", " + userSystemID + ", " + userEmail + ", " + size + ", " + page);
        return service.searchByStatus(status, size, page, userSystemID, userEmail).toArray(new ObjectBoundary[0]);
    }

    @GetMapping(path = "/byTypeStatus/{type}/{status}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ObjectBoundary[] getByTypeAndStatus(@PathVariable("type") String type , @PathVariable("status") String status, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail, @RequestParam(name = "size", required = false, defaultValue = "15") int size, @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        logger.info("*** getByTypeAndStatus " + type + ", " + status + ", " + userSystemID + ", " + userEmail + ", " + size + ", " + page);
        return service.searchByTypeAndStatus(type, status, size, page, userSystemID, userEmail).toArray(new ObjectBoundary[0]);
    }

    @GetMapping(path = "/byTypeAlias/{type}/{alias}",
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ObjectBoundary[] getByTypeAndAlias(@PathVariable("type") String type , @PathVariable("alias") String alias, @RequestParam(name = "userSystemID") String userSystemID, @RequestParam(name = "userEmail") String userEmail, @RequestParam(name = "size", required = false, defaultValue = "15") int size, @RequestParam(name = "page", required = false, defaultValue = "0") int page) {
        logger.info("*** getByTypeAndAlias " + type + ", " + alias + ", " + userSystemID + ", " + userEmail + ", " + size + ", " + page);
        return service.searchByTypeAndAlias(type, alias, size, page, userSystemID, userEmail).toArray(new ObjectBoundary[0]);
    }


}
