package ambient_intelligence.objects.interfaces;

import ambient_intelligence.data.ObjectEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ObjectCrud extends MongoRepository<ObjectEntity, String> {

    List<ObjectEntity> findAllByParent_id(
            @Param("id") String id, Pageable pageable);

    List<ObjectEntity> findAllByParent_idAndActiveIsTrue(
            @Param("id") String id, Pageable pageable);

    Optional<ObjectEntity> findByIdAndActiveIsTrue(
            @Param("id") String id);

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

    List<ObjectEntity> findAllByTypeAndAlias(@Param("type") String type, @Param("alias") String alias, Pageable pageable);
    List<ObjectEntity> findAllByTypeAndAliasAndActiveIsTrue(@Param("type") String type, @Param("alias") String alias, Pageable pageable);

}
