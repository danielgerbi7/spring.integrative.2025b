package ambient_intelligence.users.interfaces;
import ambient_intelligence.data.UserEntity;
import ambient_intelligence.users.entities.UserId;
import org.springframework.data.jpa.repository.JpaRepository;


public interface UserCrud extends JpaRepository<UserEntity, String> {
}
