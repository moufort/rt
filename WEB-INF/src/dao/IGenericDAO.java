package dao;

import java.util.List;

public interface IGenericDAO<T> {
    public List<T> findAll();

    public T findByID(Integer id);

    public Boolean save(T obj);

    public Boolean delete(Integer id);

    public Boolean update(T obj, Integer id);
}
