package com.example.demo.controller;

import com.example.demo.dto.ExpenseDTO;
import com.example.demo.dto.ReportDTO;
import com.example.demo.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
@CrossOrigin(origins = "http://localhost:5500") // frontend port
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // ✅ Get all expenses
    @GetMapping
    public List<ExpenseDTO> getAllExpenses() {
        return expenseService.getAllExpenses();
    }
@GetMapping("/group/{groupName}")
public List<ExpenseDTO> getExpensesByGroup(@PathVariable String groupName) {
    return expenseService.getExpensesByGroupName(groupName);
}

    // ✅ Get expenses by user inside a groupName
    @GetMapping("/group/{groupName}/user/{userId}")
    public List<ExpenseDTO> getExpensesByUserAndGroup(
            @PathVariable String groupName,
            @PathVariable Long userId) {
        return expenseService.getExpensesByUserAndGroupName(groupName, userId);
    }

    // ✅ Create expense
    // Frontend should send groupName instead of groupId in the JSON
    @PostMapping
    public ExpenseDTO createExpense(@RequestBody ExpenseDTO expenseDTO) {
        return expenseService.createExpense(expenseDTO);
    }

    // ✅ Group-wise report
    @GetMapping("/report")
    public List<ReportDTO> getReport() {
        return expenseService.getGroupWiseReport();
    }
}
