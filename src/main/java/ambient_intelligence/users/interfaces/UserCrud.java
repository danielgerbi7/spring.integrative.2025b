package ambient_intelligence.users.interfaces;
import ambient_intelligence.data.UserEntity;
import ambient_intelligence.users.entities.UserId;
import org.springframework.data.repository.CrudRepository;

public interface UserCrud extends CrudRepository<UserEntity, UserId>{
}
