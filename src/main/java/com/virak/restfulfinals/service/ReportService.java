package com.virak.restfulfinals.service;

import com.virak.restfulfinals.dto.ReportFilterDTO;

public interface ReportService {
    byte[] exportCsv(ReportFilterDTO filter);
    byte[] exportExcel(ReportFilterDTO filter);
    byte[] exportPdf(ReportFilterDTO filter);
}

