package ambient_intelligence.objects.interfaces;

import ambient_intelligence.data.ObjectEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ObjectCrud extends MongoRepository<ObjectEntity, String> {

    List<ObjectEntity> findAllByParent_id(
            @Param("id") String id, Pageable pageable);

    List<ObjectEntity> findAllByActiveIsTrue(Pageable pageable);

}
