package com.example.FinanceTracker.repository;

import com.example.FinanceTracker.model.CategoryPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CategoryPlanRepository extends JpaRepository<CategoryPlan, Long> {
    List<CategoryPlan> findByBudgetPlanId(Long budgetPlanId);
}
