package com.example.employeeCrud.service;

import com.example.employeeCrud.model.Employee;

import java.util.List;

public interface EmployeeService {

    /**
     * Get all employees.
     */
    List<Employee> listAll();

    /**
     * Get a single employee by id.
     * @throws com.example.employeeCrud.exception.ResourceNotFoundException if not found
     */
    Employee getById(Long id);

    /**
     * Create a new employee.
     * Should ensure email is unique.
     * @throws IllegalArgumentException if email already exists
     */
    Employee create(Employee employee);

    /**
     * Update an existing employee by id.
     * Should ensure email uniqueness if changed.
     * @throws com.example.employeeCrud.exception.ResourceNotFoundException if not found
     * @throws IllegalArgumentException if email already exists
     */
    Employee update(Long id, Employee update);

    /**
     * Delete an employee by id.
     * @throws com.example.employeeCrud.exception.ResourceNotFoundException if not found
     */
    Employee delete(Long id);
}