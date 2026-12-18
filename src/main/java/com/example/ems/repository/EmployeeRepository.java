package com.example.ems.repository;

import com.example.ems.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for {@link Employee} persistence and queries.
 */
@Repository
public interface EmployeeRepository
        extends JpaRepository<Employee, Long> {

    /** Finds all employees belonging to the given department. */
    List<Employee> findByDepartment(String department);

    /** Finds an employee by unique email address. */
    Optional<Employee> findByEmail(String email);

}
