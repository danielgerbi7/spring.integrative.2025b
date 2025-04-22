package app.messages.interfaces;

import app.messages.entities.IdGeneratorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IdGeneratorEntityCrud 
	extends JpaRepository<IdGeneratorEntity, Long>{
	

}
