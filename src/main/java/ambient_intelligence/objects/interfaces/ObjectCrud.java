package ambient_intelligence.objects.interfaces;

import ambient_intelligence.data.ObjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ObjectCrud extends JpaRepository<ObjectEntity, String> {
    List<ObjectEntity> findAllByParent_id(
            @Param("id") String id);
}
