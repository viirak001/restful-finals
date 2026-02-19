package com.virak.restfulfinals.serviceImplement;

import com.virak.restfulfinals.modelEntity.Department;
import com.virak.restfulfinals.repository.DepartmentRepository;
import com.virak.restfulfinals.service.DepartmentService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentServiceImpl implements DepartmentService {
    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    public Department save(Department department) {
        return departmentRepository.save(department);
    }

    @Override
    public Department findById(Integer id) {
        return departmentRepository.findById(id).orElse(null);
    }

    @Override
    public void delete(Integer id) {
        departmentRepository.deleteById(id);
    }

    @Override
    public Page<Department> findAll(Integer page, Integer size, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));
        return departmentRepository.findAll(pageable);
    }

    @Override
    public List<Department> searchByName(String name) {
        return departmentRepository.findByNameContainingIgnoreCase(name);
    }
}
