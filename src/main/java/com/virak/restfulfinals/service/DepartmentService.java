package com.virak.restfulfinals.service;

import com.virak.restfulfinals.modelEntity.Department;
import org.springframework.data.domain.Page;

import java.util.List;

public interface DepartmentService {
    Department save(Department department);
    Department findById(Integer id);
    void delete(Integer id);
    Page<Department> findAll(Integer page, Integer size, String sortBy);
    List<Department> searchByName(String name);
}
