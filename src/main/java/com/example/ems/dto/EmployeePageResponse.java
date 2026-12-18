package com.example.ems.dto;

import com.example.ems.entity.Employee;

import java.util.List;

/**
 * Response DTO wrapping a page of {@link Employee} records and pagination metadata.
 */
public class EmployeePageResponse {

    private List<Employee> employees;
    private Pagination pagination;

    /** Creates an {@link EmployeePageResponse} with employee content and pagination info. */
    public EmployeePageResponse(
            List<Employee> employees,
            Pagination pagination) {
        this.employees = employees;
        this.pagination = pagination;
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public Pagination getPagination() {
        return pagination;
    }

    /** Pagination metadata for a paged employee query. */
    public static class Pagination {

        private int currentPage;
        private int pageSize;
        private long totalEmployees;
        private int totalPages;
        private boolean firstPage;
        private boolean lastPage;

        /** Creates pagination metadata for a page response. */
        public Pagination(
                int currentPage,
                int pageSize,
                long totalEmployees,
                int totalPages,
                boolean firstPage,
                boolean lastPage) {

            this.currentPage = currentPage;
            this.pageSize = pageSize;
            this.totalEmployees = totalEmployees;
            this.totalPages = totalPages;
            this.firstPage = firstPage;
            this.lastPage = lastPage;
        }

        public int getCurrentPage() {
            return currentPage;
        }

        public int getPageSize() {
            return pageSize;
        }

        public long getTotalEmployees() {
            return totalEmployees;
        }

        public int getTotalPages() {
            return totalPages;
        }

        public boolean isFirstPage() {
            return firstPage;
        }

        public boolean isLastPage() {
            return lastPage;
        }
    }
}
