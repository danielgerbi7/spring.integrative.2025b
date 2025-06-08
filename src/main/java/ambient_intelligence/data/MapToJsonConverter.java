//package ambient_intelligence.data;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import jakarta.persistence.AttributeConverter;
//import jakarta.persistence.Converter;
//
//import java.util.Map;
//
//@Converter
//public class MapToJsonConverter implements AttributeConverter<Map<String, Object>, String> {
//
//    private ObjectMapper jackson;
//
//    public MapToJsonConverter() {
//        this.jackson = new ObjectMapper();
//    }
//
//    @Override
//    public String convertToDatabaseColumn(Map<String, Object> attribute) {
//        try {
//            return this.jackson
//                    .writeValueAsString(attribute);
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
//
//    @Override
//    public Map<String, Object> convertToEntityAttribute(String json) {
//        try {
//            return this.jackson.readValue(json, Map.class);
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//    }
//}
