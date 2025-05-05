package ambient_intelligence.logic;

public interface Convertor<E,B>{
    public E toEntity (B boundary);
    public B fromEntity (E entity);
}
