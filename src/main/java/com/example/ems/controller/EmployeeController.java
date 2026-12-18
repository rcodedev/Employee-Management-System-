package com.example.ems.controller;

import com.example.ems.dto.EmployeePageResponse;
import com.example.ems.entity.Employee;
import com.example.ems.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller exposing CRUD endpoints for {@link Employee} resources.
 */
@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class EmployeeController {

        private final EmployeeService employeeService;

        /** Creates the controller with constructor-injected {@link EmployeeService}. */
        public EmployeeController(EmployeeService employeeService) {
                this.employeeService = employeeService;
        }

        /** Creates a new employee and returns HTTP 201 Created. */
        @PostMapping
        public ResponseEntity<Employee> addEmployee(
                        @Valid @RequestBody Employee employee) {

                Employee savedEmployee = employeeService.saveEmployee(employee);

                return new ResponseEntity<>(
                                savedEmployee, HttpStatus.CREATED);
        }

        /** Returns all employees with HTTP 200 OK. */
        @GetMapping
        public ResponseEntity<List<Employee>> getAllEmployees() {

                List<Employee> employees = employeeService.getAllEmployees();

                return ResponseEntity.ok(employees);
        }

        /** Returns a single employee by ID with HTTP 200 OK. */
        @GetMapping("/{id}")
        public ResponseEntity<Employee> getEmployeeById(
                        @PathVariable Long id) {

                Employee employee = employeeService.getEmployeeById(id);

                return ResponseEntity.ok(employee);
        }

        /** Updates an existing employee by ID and returns HTTP 200 OK. */
        @PutMapping("/{id}")
        public ResponseEntity<Employee> updateEmployee(
                        @PathVariable Long id,
                        @Valid @RequestBody Employee employee) {

                Employee updatedEmployee = employeeService.updateEmployee(id, employee);

                return ResponseEntity.ok(updatedEmployee);
        }

        /** Deletes an employee by ID and returns HTTP 204 No Content. */
        @DeleteMapping("/{id}")
        public ResponseEntity<Void> deleteEmployee(
                        @PathVariable Long id) {

                employeeService.deleteEmployee(id);

                return ResponseEntity.noContent().build();
        }

        /** Searches employees by partial case-insensitive first name match. */
        @GetMapping("/search")
        public ResponseEntity<List<Employee>> searchEmployees(
                        @RequestParam String name) {

                return ResponseEntity.ok(
                                employeeService.searchEmployeesByName(name));
        }

        /** Filters employees by case-insensitive department name. */
        @GetMapping("/department")
        public ResponseEntity<List<Employee>> getEmployeesByDepartment(
                        @RequestParam String department) {

                return ResponseEntity.ok(
                                employeeService.getEmployeesByDepartment(department));
        }

        /**
         * Returns a paginated and sorted slice of employees wrapped in
         * {@link EmployeePageResponse}.
         */
        @GetMapping("/paginated")
        public ResponseEntity<EmployeePageResponse> getEmployeesWithPagination(
                        @RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "5") int size,
                        @RequestParam(defaultValue = "id") String sortBy,
                        @RequestParam(defaultValue = "asc") String direction) {

                Sort sort = direction.equalsIgnoreCase("desc")
                                ? Sort.by(sortBy).descending()
                                : Sort.by(sortBy).ascending();

                PageRequest pageable = PageRequest.of(page, size, sort);

                Page<Employee> employeePage = employeeService.getAllEmployees(pageable);

                EmployeePageResponse.Pagination pagination = new EmployeePageResponse.Pagination(
                                employeePage.getNumber(),
                                employeePage.getSize(),
                                employeePage.getTotalElements(),
                                employeePage.getTotalPages(),
                                employeePage.isFirst(),
                                employeePage.isLast());

                EmployeePageResponse response = new EmployeePageResponse(
                                employeePage.getContent(),
                                pagination);

                return ResponseEntity.ok(response);
        }

}
