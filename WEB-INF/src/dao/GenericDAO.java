package dao;

import java.util.List;

public interface GenericDAO<T> {
    public List<T> findAll();

    public T findByID(Integer id);

    public Boolean save(T item);
}
