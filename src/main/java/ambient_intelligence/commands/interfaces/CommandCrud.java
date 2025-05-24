/*package ambient_intelligence.commands.interfaces;
import ambient_intelligence.data.CommandEntity;
import ambient_intelligence.data.RoleType;
import ambient_intelligence.data.UserEntity;

import java.awt.print.Pageable;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;

public interface CommandCrud extends MongoRepository<CommandEntity, String> {
	List<CommandEntity> findAllByCommandRoleNot(@Param("role") RoleType role, Pageable pageable);

}*/
package ambient_intelligence.commands.interfaces;

import ambient_intelligence.data.CommandEntity;
import ambient_intelligence.data.RoleType;
import org.springframework.data.domain.Pageable; 
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CommandCrud extends MongoRepository<CommandEntity, String> {
    List<CommandEntity> findAllByRoleNot(@Param("role") RoleType role, Pageable pageable);
}




