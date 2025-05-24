package ambient_intelligence.users.interfaces;
import ambient_intelligence.data.RoleType;

import ambient_intelligence.data.UserEntity;

import org.springframework.data.domain.Pageable;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;

public interface UserCrud extends MongoRepository<UserEntity, String> {
	
	 List<UserEntity> findAllByUserId( @Param("id") String id);
	 List<UserEntity> findAllByRoleNot(@Param("role") RoleType role, Pageable pageable);
	
}
