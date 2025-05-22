package ambient_intelligence.commands.interfaces;

import ambient_intelligence.data.CommandEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface CommandCrud extends MongoRepository<CommandEntity, String> {

    //  commandId 
    @Query("{ 'commandId.commandId': :#{#commandId} }")
    List<CommandEntity> findByCommandId_CommandId(@Param("commandId") String commandId);

    //  systemID 
    @Query("{ 'commandId.systemID': :#{#systemID} }")
    List<CommandEntity> findByCommandId_SystemID(@Param("systemID") String systemID);

    // 
    @Query("{ 'commandId.commandId': :#{#commandId}, 'commandId.systemID': :#{#systemID} }")
    List<CommandEntity> findByCommandIdAndSystemID(
        @Param("commandId") String commandId,
        @Param("systemID") String systemID
    );
}



