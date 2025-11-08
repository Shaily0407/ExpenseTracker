/*package com.example.demo.service;

import com.example.demo.dto.ExpenseDTO;
import com.example.demo.model.Expense;
import com.example.demo.model.User;
import com.example.demo.model.Group;
import com.example.demo.repository.ExpenseRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.GroupRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          UserRepository userRepository,
                          GroupRepository groupRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
    }

    // ✅ Get all expenses
    public List<ExpenseDTO> getAllExpenses() {
        return expenseRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Get expenses by group
    public List<ExpenseDTO> getExpensesByGroup(Long groupId) {
        return expenseRepository.findByGroupId(groupId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Get expenses by user inside a group
    public List<ExpenseDTO> getExpensesByUserAndGroup(Long groupId, Long userId) {
        return expenseRepository.findByGroupIdAndUserId(groupId, userId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Create expense
    public ExpenseDTO createExpense(ExpenseDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Group group = groupRepository.findById(dto.getGroupId())
                .orElseThrow(() -> new RuntimeException("Group not found"));

        Expense expense = new Expense(dto.getDescription(), dto.getAmount(), user, group);
        Expense saved = expenseRepository.save(expense);

        return mapToDTO(saved);
    }

    // ✅ Helper method (safe mapping)
    private ExpenseDTO mapToDTO(Expense expense) {
        return new ExpenseDTO(
                expense.getId(),
                expense.getDescription(),
                expense.getAmount(),
                expense.getUser() != null ? expense.getUser().getId() : null,
                expense.getGroup() != null ? expense.getGroup().getId() : null
        );
    }
}
*/
 /* 
package com.example.demo.service;

import com.example.demo.dto.ExpenseDTO;
import com.example.demo.dto.ReportDTO;
import com.example.demo.model.Expense;
import com.example.demo.model.User;
import com.example.demo.model.Group;
import com.example.demo.repository.ExpenseRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.GroupRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          UserRepository userRepository,
                          GroupRepository groupRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
    }

    // ✅ Get all expenses
    public List<ExpenseDTO> getAllExpenses() {
        return expenseRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Get expenses by group
    public List<ExpenseDTO> getExpensesByGroup(Long groupId) {
        return expenseRepository.findByGroupId(groupId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Get expenses by user inside a group
    public List<ExpenseDTO> getExpensesByUserAndGroup(Long groupId, Long userId) {
        return expenseRepository.findByGroupIdAndUserId(groupId, userId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Create expense
    public ExpenseDTO createExpense(ExpenseDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        Group group = groupRepository.findById(dto.getGroupId())
                .orElseThrow(() -> new RuntimeException("Group not found"));

        Expense expense = new Expense(dto.getDescription(), dto.getAmount(), user, group);
        Expense saved = expenseRepository.save(expense);

        return mapToDTO(saved);
    }

    // ✅ Reports - Group wise
    public List<ReportDTO> getGroupWiseReport() {
        return expenseRepository.getGroupWiseReport();
    }

    // ✅ Helper method (safe mapping)
    private ExpenseDTO mapToDTO(Expense expense) {
        return new ExpenseDTO(
                expense.getId(),
                expense.getDescription(),
                expense.getAmount(),
                expense.getUser() != null ? expense.getUser().getId() : null,
                expense.getGroup() != null ? expense.getGroup().getId() : null
        );
    }
}*/
package com.example.demo.service;

import com.example.demo.dto.ExpenseDTO;
import com.example.demo.dto.ReportDTO;
import com.example.demo.model.Expense;
import com.example.demo.model.User;
import com.example.demo.model.Group;
import com.example.demo.repository.ExpenseRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.repository.GroupRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;

    public ExpenseService(ExpenseRepository expenseRepository,
                          UserRepository userRepository,
                          GroupRepository groupRepository) {
        this.expenseRepository = expenseRepository;
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
    }

    // ✅ Get all expenses
    public List<ExpenseDTO> getAllExpenses() {
        return expenseRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Get expenses by group name
    public List<ExpenseDTO> getExpensesByGroupName(String groupName) {
        return expenseRepository.findByGroup_GroupName(groupName).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Get expenses by user inside a group
    public List<ExpenseDTO> getExpensesByUserAndGroupName(String groupName, Long userId) {
        return expenseRepository.findByGroup_GroupNameAndUser_Id(groupName, userId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ Create expense (linking to Group object)
    public ExpenseDTO createExpense(ExpenseDTO dto) {
        // 1️⃣ Fetch User
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2️⃣ Fetch Group by name, or create new
        Group group = groupRepository.findByGroupName(dto.getGroupName());
        if (group == null) {
            group = new Group(dto.getGroupName());

                group = groupRepository.saveAndFlush(group); // ✅ important
        }

        // 3️⃣ Save Expense with full Group object (important!)
        Expense expense = new Expense(dto.getDescription(), dto.getAmount(), user, group);
        Expense saved = expenseRepository.save(expense);

        // 4️⃣ Return DTO
        return mapToDTO(saved);
    }

    // ✅ Group-wise report
    public List<ReportDTO> getGroupWiseReport() {
        return expenseRepository.getGroupWiseReport();
    }

    // ✅ Helper: map Expense -> ExpenseDTO safely
    private ExpenseDTO mapToDTO(Expense expense) {
        return new ExpenseDTO(
                expense.getId(),
                expense.getDescription(),
                expense.getAmount(),
                expense.getUser() != null ? expense.getUser().getId() : null,
                expense.getGroup() != null ? expense.getGroup().getGroupName() : "No Group"
        );
    }
}
