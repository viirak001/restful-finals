package com.virak.restfulfinals.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeDTO {
    private Integer id;
    private String firstName;
    private String lastName;
    private String email;
    private String position;
    private String status;
    private String departmentName;
    public EmployeeDTO() {}
    public EmployeeDTO(Integer id, String firstName, String lastName,
                       String email, String position, String status,
                       String departmentName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.position = position;
        this.status = status;
        this.departmentName = departmentName;
    }
}
