package com.ssouz.AgendamentoOnline.services;

import com.ssouz.AgendamentoOnline.models.ServiceProvided;
import com.ssouz.AgendamentoOnline.repositories.ServiceProvidedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ServiceProvidedService implements CrudService<ServiceProvided> {

    @Autowired
    private ServiceProvidedRepository repository;

    @Override
    public ServiceProvided add(ServiceProvided entity) {
        return repository.save(entity);
    }

    @Override
    public List<ServiceProvided> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<ServiceProvided> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public ServiceProvided update(ServiceProvided entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }
}
