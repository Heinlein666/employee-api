package com.example.employeeCrud.repository;

import com.example.employeeCrud.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Data Access layer for Employee entity.
 * Extends JpaRepository to get CRUD, pagination, and sorting for free.
 *
 * Common methods inherited from JpaRepository:
 * - save(entity)
 * - findById(id)
 * - findAll()
 * - deleteById(id)
 * - existsById(id)
 * - findAll(Pageable pageable) // pagination
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    /**
     * Derived query method — Spring Data parses the method name and builds the query.
     * @return true if an Employee with the given email already exists.
     */
    boolean existsByEmail(String email);

    /**
     * Find an Employee by its unique email.
     */
    Optional<Employee> findByEmail(String email);
}