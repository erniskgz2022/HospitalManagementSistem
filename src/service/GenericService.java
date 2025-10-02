package service;

public interface GenericService <T>{
    String add (Long hospitalId, T t);
    void remove (Long id);
    String updateById(Long id, T t);
}
