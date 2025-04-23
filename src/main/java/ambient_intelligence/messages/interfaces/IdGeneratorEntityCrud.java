package ambient_intelligence.messages.interfaces;

import ambient_intelligence.data.IdGeneratorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IdGeneratorEntityCrud 
	extends JpaRepository<IdGeneratorEntity, Long>{
	

}
