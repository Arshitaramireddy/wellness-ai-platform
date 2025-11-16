package com.wellness.profiles.service;

import java.util.List;

public interface CrudService<T,ID> {
    T create(T dto);

    T getById(ID id);

    List<T> getAll();

    T update(ID id, T updatedDto);

    void delete(ID id);
}
