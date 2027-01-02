package DataAccess;

import java.util.List;

import Infrastructure.GymException;

/** Contrato CRUD que cumplen todos los DAO. T es el DTO de cada tabla. */
public interface IDAO<T> {
    void    add(T dto)     throws GymException;
    void    update(T dto)  throws GymException;
    List<T> readAll()      throws GymException;
    T       read(int id)   throws GymException;
    void    delete(int id) throws GymException;
}