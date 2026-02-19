package com.virak.restfulfinals.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Getter
@Setter
public class ReportFilterDTO {
    private String departmentName;
    private String position;
    private String status;
    private LocalDate startDate;
    private LocalDate endDate;
}
