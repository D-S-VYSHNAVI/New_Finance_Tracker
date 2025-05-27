package com.example.FinanceTracker.repository;

import com.example.FinanceTracker.model.BudgetPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BudgetPlanRepository extends JpaRepository<BudgetPlan, Long> {
    List<BudgetPlan> findByUserId(Long userId);
}
