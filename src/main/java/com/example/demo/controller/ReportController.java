
package com.example.demo.controller;

import com.example.demo.dto.ReportDTO;
import com.example.demo.service.ReportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    // API endpoint → /reports/groupwise
    @GetMapping("/api/reports/groupwise")
    public List<ReportDTO> getGroupWiseReport() {
        return reportService.getGroupWiseReport();
    }
}
