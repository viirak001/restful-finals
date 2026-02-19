package com.virak.restfulfinals.controller;

import com.virak.restfulfinals.modelEntity.Employee;
import com.virak.restfulfinals.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    // Get All Employees (Pagination):
    @GetMapping
    public Page<Employee> getAllEmployees(
            @RequestParam(defaultValue = "0") Integer page,
            @RequestParam(defaultValue = "10") Integer size,
            @RequestParam(defaultValue = "id") String sortBy
    ) {
        return employeeService.findAll(page, size, sortBy);
    }
    // Get Employee By ID:
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Integer id) {
        return employeeService.findById(id);
    }
    // Create Employee:
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.save(employee);
    }
    // Update Employee:
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Integer id,
                                   @RequestBody Employee employee) {
        Employee existing = employeeService.findById(id);
        existing.setFirstName(employee.getFirstName());
        existing.setLastName(employee.getLastName());
        existing.setEmail(employee.getEmail());
        existing.setPosition(employee.getPosition());
        existing.setStatus(employee.getStatus());
        existing.setDepartment(employee.getDepartment());
        return employeeService.save(existing);
    }
    // Delete Employee:
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Integer id) {
        employeeService.delete(id);
    }
    // Search by Name:
    @GetMapping("/api/v1/search")
    public Object searchEmployee(@RequestParam String name) {
        return employeeService.searchByName(name);
    }
}
