package com.wellness.profiles.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Reusable CRUD implementation based on Spring Data JPA with detailed logging.
 *
 * @param <T>  the Entity type
 * @param <ID> the Entity's primary key (UUID, etc.)
 */
@Slf4j
@RequiredArgsConstructor
@Transactional
public abstract class AbstractCrudService<T, ID> implements CrudService<T, ID> {

    private final JpaRepository<T, ID> repository;

    @Override
    public T create(T entity) {
        T saved = repository.save(entity);
        log.info("Created entity: {}", saved);
        return saved;
    }

    @Override
    public T getById(ID id) {
        return repository.findById(id).orElseThrow(() -> {
            log.warn("Entity not found with ID: {}", id);
            return new EntityNotFoundException("Entity not found with ID: " + id);
        });
    }

    @Override
    public List<T> getAll() {
        List<T> result = repository.findAll();
        log.info("Fetched {} entities", result.size());
        return result;
    }

    @Override
    public T update(ID id, T updatedEntity) {
        if (!repository.existsById(id)) {
            log.warn("Cannot update: entity not found with ID: {}", id);
            throw new EntityNotFoundException("Cannot update: entity not found with ID: " + id);
        }
        T saved = repository.save(updatedEntity);
        log.info("Updated entity with ID {}", id);
        return saved;
    }

    @Override
    public void delete(ID id) {
        if (!repository.existsById(id)) {
            log.warn("Cannot delete: entity not found with ID: {}", id);
            throw new EntityNotFoundException("Cannot delete: entity not found with ID: " + id);
        }
        repository.deleteById(id);
        log.info("Deleted entity with ID: {}", id);
    }
}
