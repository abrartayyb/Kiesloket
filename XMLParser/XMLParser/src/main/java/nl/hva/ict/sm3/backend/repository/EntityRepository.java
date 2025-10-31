package nl.hva.ict.sm3.backend.repository;

import java.util.List;


public interface EntityRepository<E> {
    List<E> findAll();
    E findById(long id);
    E save(E entity);
    E deleteByID(long id);
    E saveAll(List<E> entities);
}
