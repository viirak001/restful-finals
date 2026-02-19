package com.virak.restfulfinals.controller;

import com.virak.restfulfinals.dto.ReportFilterDTO;
import com.virak.restfulfinals.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class ReportController {
    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }
    // Example endpoint to generate CSV:
    @PostMapping("/api/v1/employees/csv")
    public ResponseEntity<byte[]> exportEmployeesCsv(@RequestBody ReportFilterDTO filter) {
        byte[] data = reportService.exportCsv(filter);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=employees.csv")
                .body(data);
    }
    // Example endpoint to generate Excel:
    @PostMapping("/api/v1/employees/excel")
    public ResponseEntity<byte[]> exportEmployeesExcel(@RequestBody ReportFilterDTO filter) {
        byte[] data = reportService.exportExcel(filter);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=employees.xlsx")
                .body(data);
    }
    // Example endpoint to generate PDF:
    @PostMapping("/api/v1/employees/pdf")
    public ResponseEntity<byte[]> exportEmployeesPdf(@RequestBody ReportFilterDTO filter) {
        byte[] data = reportService.exportPdf(filter);
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=employees.pdf")
                .body(data);
    }
}
