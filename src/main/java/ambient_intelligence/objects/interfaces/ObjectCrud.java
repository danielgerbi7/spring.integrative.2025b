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

    List<ObjectEntity> findAllByAlias(@Param("alias") String alias, Pageable pageable);
    List<ObjectEntity> findAllByAliasAndActiveIsTrue(@Param("alias") String alias, Pageable pageable);

    //pattern
    List<ObjectEntity> findAllByAliasLike(@Param("pattern") String pattern, Pageable pageable);
    List<ObjectEntity> findAllByAliasLikeAndActiveIsTrue(@Param("pattern") String pattern, Pageable pageable);

    List<ObjectEntity> findAllByType(@Param("type") String type, Pageable pageable);
    List<ObjectEntity> findAllByTypeAndActiveIsTrue(@Param("type") String type, Pageable pageable);

    List<ObjectEntity> findAllByStatus(@Param("status") String status, Pageable pageable);
    List<ObjectEntity> findAllByStatusAndActiveIsTrue(@Param("status") String status, Pageable pageable);

    List<ObjectEntity> findAllByTypeAndStatus(@Param("type") String type, @Param("status") String status, Pageable pageable);
    List<ObjectEntity> findAllByTypeAndStatusAndActiveIsTrue(@Param("type") String type, @Param("status") String status, Pageable pageable);

}
