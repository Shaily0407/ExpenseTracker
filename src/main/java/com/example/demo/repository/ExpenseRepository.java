package com.example.demo.repository;

import com.example.demo.dto.ReportDTO;
import com.example.demo.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByGroupId(Long groupId);

    List<Expense> findByGroupIdAndUserId(Long groupId, Long userId);
List<Expense> findByGroup_GroupName(String groupName);

List<Expense> findByGroup_GroupNameAndUser_Id(String groupName, Long userId);

    // ✅ Use correct version based on your Expense entity
   


@Query("SELECT new com.example.demo.dto.ReportDTO(e.group.groupName, SUM(e.amount)) " +
       "FROM Expense e GROUP BY e.group.groupName")
List<ReportDTO> getGroupWiseReport();

}
