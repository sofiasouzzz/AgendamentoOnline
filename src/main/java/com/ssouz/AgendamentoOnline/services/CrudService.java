package com.ssouz.AgendamentoOnline.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CrudService<T> {
    T add(T entity);
    List<T> findAll();
    Optional<T> findById(UUID id);
    T update(T entity);
    void deleteById(UUID id);
}
