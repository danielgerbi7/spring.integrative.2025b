package app.users.interfaces;
import app.users.entities.UserEntity;
import app.users.entities.UserId;
import org.springframework.data.repository.CrudRepository;

public interface UserCrud extends CrudRepository<UserEntity, UserId>{
}
