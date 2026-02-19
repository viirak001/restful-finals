package com.virak.restfulfinals.controller;

import com.virak.restfulfinals.modelEntity.Department;
import com.virak.restfulfinals.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    public List<Department> getAll(@RequestParam(defaultValue = "0") Integer page,
                                    @RequestParam(defaultValue = "10") Integer size,
                                   @RequestParam(defaultValue = "id") String sortBy){
        return departmentService.findAll(page, size, sortBy).getContent();
    }
    @GetMapping("/{id}")
    public Department getById(@PathVariable Integer id) {
    return departmentService.findById(id);
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        departmentService.delete(id);
    }
    @GetMapping("/api/v1/search")
    public List<Department> searchByName(@RequestParam String name) {
        return departmentService.searchByName(name);
    }
}
