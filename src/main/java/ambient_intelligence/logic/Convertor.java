package ambient_intelligence.logic;

public interface Convertor<E,B>{
    E toEntity (B boundary);
    B fromEntity (E entity);
}
