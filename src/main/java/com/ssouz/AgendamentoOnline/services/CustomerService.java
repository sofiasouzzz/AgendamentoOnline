package com.ssouz.AgendamentoOnline.services;

import com.ssouz.AgendamentoOnline.models.Customer;
import com.ssouz.AgendamentoOnline.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerService implements CrudService<Customer> {

    @Autowired
    private CustomerRepository repository;

    @Override
    public Customer add(Customer entity) {
        return repository.save(entity);
    }

    @Override
    public List<Customer> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Customer> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Customer update(Customer entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }
}
