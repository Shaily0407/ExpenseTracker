package com.example.demo.dto;
import com.example.demo.dto.ExpenseDTO;

public class ExpenseDTO {
    private Long id;
    private String description;
    private Double amount;
    private Long userId;
    private String groupName;  // <-- now using groupName

    public ExpenseDTO() {}

    public ExpenseDTO(Long id, String description, Double amount, Long userId, String groupName) {
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.userId = userId;
        this.groupName = groupName;
    }

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getGroupName() { return groupName; }
    public void setGroupName(String groupName) { this.groupName = groupName; }
}

