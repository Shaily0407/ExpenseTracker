package com.example.demo.service;

import com.example.demo.dto.ReportDTO;
import com.example.demo.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    private final ExpenseRepository expenseRepository;

    public ReportService(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    // Group wise report
    public List<ReportDTO> getGroupWiseReport() {
        return expenseRepository.getGroupWiseReport();
    }
}

