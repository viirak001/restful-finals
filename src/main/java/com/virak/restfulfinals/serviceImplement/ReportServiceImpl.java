package com.virak.restfulfinals.serviceImplement;

import com.virak.restfulfinals.dto.ReportFilterDTO;
import com.virak.restfulfinals.service.ReportService;

public class ReportServiceImpl implements ReportService {
    @Override
    public byte[] exportCsv(ReportFilterDTO filter) {
        String content = "ID, Name, Position, Department, Status, Date\n1, Demo User, Developer, IT, Active, 2026-01-01";
        return content.getBytes();
    }

    @Override
    public byte[] exportExcel(ReportFilterDTO filter) {
        String content = "Excel file content demo with filters applied";
        return content.getBytes();
    }

    @Override
    public byte[] exportPdf(ReportFilterDTO filter) {
        String content = "PDF file content demo with filters applied";
        return content.getBytes();
    }
}
