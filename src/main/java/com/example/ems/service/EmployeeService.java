package com.example.ems.service;

import com.example.ems.entity.Employee;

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
}
