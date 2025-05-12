package ambient_intelligence.users.interfaces;
import ambient_intelligence.data.UserEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface UserCrud extends MongoRepository<UserEntity, String> {
}
