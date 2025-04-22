package ambient_intelligence;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {

    @Value("${spring.application.name}")
    private String systemID;

    public String getSystemId() {
        return systemID;
    }
}
