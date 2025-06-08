package ambient_intelligence.objects;

import ambient_intelligence.data.RoleType;
import ambient_intelligence.logic.ObjectService;
import ambient_intelligence.logic.UserService;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.entities.ObjectId;
import ambient_intelligence.users.boundaries.UserBoundary;
import ambient_intelligence.users.entities.UserId;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("ManualGeneration")
public class ObjectInitializer implements CommandLineRunner {
    private ObjectService objectService;
    private UserService userService;

    private final Log logger = LogFactory.getLog(ObjectInitializer.class);

    public ObjectInitializer(ObjectService objectService, UserService userService) {
        this.objectService = objectService;
        this.userService = userService;
    }

    @Override
    public void run(String... args) {

        this.userService
            .deleteAllUsers();

        this.objectService
                .deleteAllObjects();

        UserBoundary op =
                this.userService.createUser(new UserBoundary(new UserId("y@gmail.com"),
                        RoleType.OPERATOR, "yarden"));

        logger.info(op);

        UserBoundary test =
                this.userService.createUser(new UserBoundary(new UserId("test@gmail.com"),
                        RoleType.END_USER, "test"));

        logger.info(test);

        UserBoundary admin =
                this.userService.createUser(new UserBoundary(new UserId("admin@gmail.com"),
                        RoleType.ADMIN, "test"));

        logger.info(admin);


        ObjectBoundary parent = this.objectService
                .create(new ObjectBoundary("Hello World", "test", "test", false, op.getUserId()));

        logger.info(parent);

        ObjectBoundary child = this.objectService
                .create(new ObjectBoundary("How are you?", "test", "test", true, op.getUserId()));

        logger.info(child);

        ObjectId parentId = parent.getId();
        ObjectId childId = child.getId();

        this.objectService.bindObject(parentId.getSystemID(), parentId.getObjectId(), childId.getSystemID(), childId.getObjectId());

        logger.info("bind has been established parent: " + parentId + ", child: " + childId);
    }
}