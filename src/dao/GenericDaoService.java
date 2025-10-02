package dao;

public interface GenericDaoService<T>{
    String add (Long hospitalId, T t);
    void remove (Long id);
    String updateById(Long id, T t);
}
