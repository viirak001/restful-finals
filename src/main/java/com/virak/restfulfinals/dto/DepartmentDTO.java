package com.virak.restfulfinals.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DepartmentDTO {
    private Integer id;
    private String name;
    private int employeeCount;
    public DepartmentDTO() {}
    public DepartmentDTO(Integer id, String name, Integer employeeCount) {
        this.id = id;
        this.name = name;
        this.employeeCount = employeeCount;
    }
}