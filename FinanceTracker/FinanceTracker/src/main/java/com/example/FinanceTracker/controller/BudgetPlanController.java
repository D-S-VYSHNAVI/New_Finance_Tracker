package com.example.FinanceTracker.controller;

import com.example.FinanceTracker.model.BudgetPlan;
import com.example.FinanceTracker.service.BudgetPlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/budgetplans")
@CrossOrigin
public class BudgetPlanController {

    private final BudgetPlanService budgetPlanService;

    public BudgetPlanController(BudgetPlanService budgetPlanService) {
        this.budgetPlanService = budgetPlanService;
    }

    @GetMapping("/")
    public ResponseEntity<List<BudgetPlan>> getAllBudgetPlans() {
        List<BudgetPlan> budgetPlans = budgetPlanService.getAllBudgetPlans();
        return ResponseEntity.ok(budgetPlans);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BudgetPlan> getBudgetPlanById(@PathVariable Long id) {
        BudgetPlan budgetPlan = budgetPlanService.getBudgetPlanById(id);
        return ResponseEntity.ok(budgetPlan);
    }
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BudgetPlan>> getBudgetPlansByUserId(@PathVariable Long userId) {
        List<BudgetPlan> budgetPlans = budgetPlanService.getBudgetPlansByUserId(userId);
        return ResponseEntity.ok(budgetPlans);
    }

    // Create BudgetPlan requires userId from URL path
    @PostMapping("/user/{userId}")
    public ResponseEntity<BudgetPlan> createBudgetPlan(@PathVariable Long userId, @RequestBody BudgetPlan budgetPlan) {
        BudgetPlan createdPlan = budgetPlanService.createBudgetPlan(userId, budgetPlan);
        return ResponseEntity.ok(createdPlan);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BudgetPlan> updateBudgetPlan(@PathVariable Long id, @RequestBody BudgetPlan budgetPlanDetails) {
        BudgetPlan updatedPlan = budgetPlanService.updateBudgetPlan(id, budgetPlanDetails);
        return ResponseEntity.ok(updatedPlan);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBudgetPlan(@PathVariable Long id) {
        budgetPlanService.deleteBudgetPlan(id);
        return ResponseEntity.noContent().build();
    }
}
