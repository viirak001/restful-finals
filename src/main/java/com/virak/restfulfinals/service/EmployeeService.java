package com.virak.restfulfinals.service;

import com.virak.restfulfinals.modelEntity.Employee;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EmployeeService {
    Employee save(Employee employee);
    Employee findById(Integer id);
    void delete(Integer id);
    Page<Employee> findAll(Integer Page, Integer size, String sortBy);
    List<Employee> searchByName(String name);
}
