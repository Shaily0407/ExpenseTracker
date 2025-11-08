package com.example.demo.dto;

//import java.math.BigDecimal;

public class ReportDTO {

    private String groupName;
    private Double totalAmount;

    // Constructor
    public ReportDTO(String groupName, Double totalAmount) {
        this.groupName = groupName;
        this.totalAmount = totalAmount;
    }

    // Getters
    public String getGroupName() {
        return groupName;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    // Setters (optional)
    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }
}
