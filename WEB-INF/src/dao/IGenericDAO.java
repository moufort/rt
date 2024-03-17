package dao;

import java.util.List;

import exceptions.DuplicateValueException;

public interface IGenericDAO<T> {
    public List<T> findAll();

    public T findByID(Integer id);

    public T save(T obj) throws DuplicateValueException;

    public Boolean delete(Integer id);

    public Boolean update(T obj, Integer id);
}
