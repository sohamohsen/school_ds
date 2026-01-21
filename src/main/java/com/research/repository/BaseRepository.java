package com.research.repository;

import com.research.excepion.DuplicateIdException;
import com.research.excepion.NotFoundException;
import com.research.model.BaseEntity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class BaseRepository<T extends BaseEntity> {
    protected final Map<Integer, T> storage = new HashMap<>();
    private int nextId = 1;

    public T save(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }

        if (entity.getId() == 0) {
            entity.setId(generateId());
        } else if (storage.containsKey(entity.getId())) {
            throw new DuplicateIdException(getEntityName(), entity.getId());
        }

        storage.put(entity.getId(), entity);
        return entity;
    }

    public T update(T entity) {
        if (entity == null) {
            throw new IllegalArgumentException("Entity cannot be null");
        }

        if (!storage.containsKey(entity.getId())) {
            throw new NotFoundException(getEntityName(), entity.getId());
        }

        storage.put(entity.getId(), entity);
        return entity;
    }

    public T findById(int id) {
        T entity = storage.get(id);
        if (entity == null) {
            throw new NotFoundException(getEntityName(), id);
        }
        return entity;
    }

    public List<T> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void delete(int id) {
        if (!storage.containsKey(id)) {
            throw new NotFoundException(getEntityName(), id);
        }
        storage.remove(id);
    }

    public boolean existsById(int id) {
        return storage.containsKey(id);
    }

    protected int generateId() {
        return nextId++;
    }

    protected abstract String getEntityName();

    public int count() {
        return storage.size();
    }
}