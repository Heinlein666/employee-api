package com.example.employeeCrud.service.impl;

import com.example.employeeCrud.exception.ResourceNotFoundException;
import com.example.employeeCrud.model.Employee;
import com.example.employeeCrud.repository.EmployeeRepository;
import com.example.employeeCrud.service.EmployeeService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Business logic for Employee.
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    // Constructor injection (preferred)
    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Employee> listAll() {
        return repository.findAll();
    }

    @Override
    public Employee getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee id=" + id + " not found"));
    }

    @Override
    @Transactional
    public Employee create(Employee employee) {
        // enforce email uniqueness at business layer (in addition to DB unique constraint)
        if (repository.existsByEmail(employee.getEmail())) {
            throw new IllegalArgumentException("Email already exists: " + employee.getEmail());
        }
        return repository.save(employee);
    }

    @Override
    @Transactional
    public Employee update(Long id, Employee update) {
        Employee existing = getById(id);

        // If email is changed, ensure uniqueness
        String newEmail = update.getEmail();
        if (newEmail != null && !newEmail.equalsIgnoreCase(existing.getEmail())
                && repository.existsByEmail(newEmail)) {
            throw new IllegalArgumentException("Email already exists: " + newEmail);
        }

        existing.setName(update.getName());
        existing.setEmail(update.getEmail());
        existing.setPhone(update.getPhone());

        return repository.save(existing);
    }

    @Override
    @Transactional
    public Employee delete(Long id) {
        Employee existing = getById(id); // throws ResourceNotFoundException if not found
        repository.delete(existing);
        return existing;
    }
}
