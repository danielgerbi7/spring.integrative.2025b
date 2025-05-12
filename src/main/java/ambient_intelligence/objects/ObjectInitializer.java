package ambient_intelligence.objects;

import ambient_intelligence.logic.ObjectService;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("ManualGeneration")
public class ObjectInitializer implements CommandLineRunner {
    private ObjectService objectService;
    private final Log logger = LogFactory.getLog(ObjectInitializer.class);

    public ObjectInitializer(ObjectService objectService) {
        this.objectService = objectService;
    }

    @Override
    public void run(String... args) {
        this.objectService
                .deleteAllObjects();

        logger.info(
            this.objectService
                    .create(new ObjectBoundary("Hello World", "test", "test")));
    }
}