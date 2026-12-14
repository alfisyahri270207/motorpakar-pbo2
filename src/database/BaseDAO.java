package database;

import java.util.List;

public interface BaseDAO<T> {
    boolean insert(T obj);
    boolean update(T obj);
    boolean delete(String id);
    List<T> getAll();
}
