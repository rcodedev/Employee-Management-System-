package com.example.ems.service;

import com.example.ems.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

/**
 * Service contract for employee management operations.
 */
public interface EmployeeService {

    /** Persists a new employee record. */
    Employee saveEmployee(Employee employee);

    /** Returns all employees. */
    List<Employee> getAllEmployees();

    /** Returns an employee by ID or throws if not found. */
    Employee getEmployeeById(Long id);

    /** Updates an existing employee's details by ID. */
    Employee updateEmployee(Long id, Employee employee);

    /** Deletes an existing employee by ID. */
    void deleteEmployee(Long id);

    /** Searches employees whose first name contains the given text. */
    List<Employee> searchEmployeesByName(String name);

    /** Returns all employees in the specified department. */
    List<Employee> getEmployeesByDepartment(String department);

    /** Returns a page of employees according to the given pagination and sorting. */
    Page<Employee> getAllEmployees(Pageable pageable);
}
