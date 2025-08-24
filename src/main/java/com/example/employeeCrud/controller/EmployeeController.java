package com.example.employeeCrud.controller;

import com.example.employeeCrud.model.Employee;
import com.example.employeeCrud.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * REST controller exposing CRUD endpoints for Employee.
 */
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    // Constructor injection is preferred
    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    /**
     * Create a new employee.
     * @param req validated Employee payload
     * @return 201 Created with Location header and created entity
     */
    @PostMapping
    public ResponseEntity<Employee> create(@Valid @RequestBody Employee req) {
        Employee created = service.create(req);
        return ResponseEntity
                .created(URI.create("/api/employees/" + created.getId()))
                .body(created);
    }

    /**
     * Retrieve all employees.
     */
    @GetMapping
    public List<Employee> list() {
        return service.listAll();
    }

    /**
     * Retrieve a single employee by id.
     */
    @GetMapping("/{id}")
    public Employee get(@PathVariable Long id) {
        return service.getById(id);
    }

    /**
     * Update an existing employee by id.
     * Entire entity is replaced with provided fields.
     */
    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @Valid @RequestBody Employee req) {
        return service.update(id, req);
    }

    /**
     * Delete an employee by id.
     * Returns the deleted employee object.
     */
    @DeleteMapping("/{id}")
    public Employee delete(@PathVariable Long id) {
        return service.delete(id);
    }
}
