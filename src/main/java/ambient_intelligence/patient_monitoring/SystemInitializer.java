package ambient_intelligence.patient_monitoring;

import ambient_intelligence.commands.boundaries.CommandBoundary;
import ambient_intelligence.commands.boundaries.TargetObjectBoundary;
import ambient_intelligence.data.RoleType;
import ambient_intelligence.logic.CommandService;
import ambient_intelligence.logic.ObjectService;
import ambient_intelligence.logic.UserService;
import ambient_intelligence.objects.boundaries.ObjectBoundary;
import ambient_intelligence.objects.boundaries.UserIdBoundary;
import ambient_intelligence.patient_monitoring.boundaries.PatientUserDetails;
import ambient_intelligence.patient_monitoring.boundaries.UserDetails;
import ambient_intelligence.users.boundaries.UserBoundary;
import ambient_intelligence.users.entities.UserId;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@Profile("TestSystem")
public class SystemInitializer implements CommandLineRunner {
    private ObjectService objectService;
    private UserService userService;
    private CommandService commandService;
    PasswordEncoder passwordEncoder;



    private final Log logger = LogFactory.getLog(SystemInitializer.class);

    public SystemInitializer(ObjectService objectService, UserService userService, CommandService commandService) {
        this.objectService = objectService;
        this.userService = userService;
        this.commandService = commandService;
        this.passwordEncoder = PasswordEncoderFactories.createDelegatingPasswordEncoder();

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

        ObjectBoundary hospital = this.objectService.create(
                new ObjectBoundary("y@gmail.com", "hospital", "online", true, op.getUserId()));

        logger.info(hospital);

        logger.info(op);

        UserBoundary nurse =
                this.userService.createUser(new UserBoundary(new UserId("nurse@gmail.com"),
                        RoleType.END_USER, "jerbi"));

        logger.info(nurse);

        UserBoundary patient =
                this.userService.createUser(new UserBoundary(new UserId("patient@gmail.com"),
                        RoleType.END_USER, "yarden"));

        logger.info(patient);

        /*ObjectBoundary temp = this.objectService
                .create(new ObjectBoundary("temp", "temp", "temp", true, nurse.getUserId()));*/

        String patientHash = passwordEncoder.encode("1234");
        String nurseHash = passwordEncoder.encode("1234");

        UserDetails nurseDetails = new UserDetails(UserType.NURSE, nurseHash);
        UserDetails patientDetails = new PatientUserDetails(UserType.PATIENT, patientHash, 40);

        Object nurseObj = commandService.invokeCommand(new CommandBoundary(CommandType.REGISTER_NEW_USER.name(),
                new UserIdBoundary(nurse.getUserId()),
                new TargetObjectBoundary(hospital.getId()),
                Map.of("userDetails", nurseDetails)))
                .getFirst();

        logger.info(nurseObj);

        Object patientObj = commandService.invokeCommand(new CommandBoundary(CommandType.REGISTER_NEW_USER.name(),
                        new UserIdBoundary(patient.getUserId()),
                        new TargetObjectBoundary(hospital.getId()),
                        Map.of("userDetails", patientDetails)))
                .getFirst();

        logger.info(patientObj);

        commandService.invokeCommand(new CommandBoundary(CommandType.BIND_PATIENT_TO_NURSE.name(),
                        new UserIdBoundary(nurse.getUserId()),
                        new TargetObjectBoundary(((ObjectBoundary) patientObj).getId()),
                        Map.of()))
                .getFirst();

        logger.info("bind patient " + ((ObjectBoundary) patientObj).getId().getObjectId() + " to nurse " + nurse.getUserId().getEmail());
    }
}