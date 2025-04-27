package ambient_intelligence.objects.interfaces;

import ambient_intelligence.data.ObjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ObjectCrud extends JpaRepository<ObjectEntity, String> {

}
