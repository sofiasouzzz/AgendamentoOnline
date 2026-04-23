package com.ssouz.AgendamentoOnline.services;

import com.ssouz.AgendamentoOnline.models.Employee;
import com.ssouz.AgendamentoOnline.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EmployeeService implements CrudService<Employee> {

    @Autowired
    private EmployeeRepository repository;

    @Override
    public Employee add(Employee entity) {
        return repository.save(entity);
    }

    @Override
    public List<Employee> findAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Employee> findById(UUID id) {
        return repository.findById(id);
    }

    @Override
    public Employee update(Employee entity) {
        return repository.save(entity);
    }

    @Override
    public void deleteById(UUID id) {
        repository.deleteById(id);
    }
}
