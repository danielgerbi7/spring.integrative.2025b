package app.objects.interfaces;

import app.objects.entities.UserEntity;
import app.objects.entities.UserID;
import org.springframework.data.repository.CrudRepository;

public interface UserCrud extends CrudRepository<UserEntity, UserID>{
}
