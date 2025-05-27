package com.example.FinanceTracker.controller;

import com.example.FinanceTracker.model.CategoryPlan;
import com.example.FinanceTracker.service.CategoryPlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categoryplans")
@CrossOrigin
public class CategoryPlanController {

    private final CategoryPlanService categoryPlanService;

    public CategoryPlanController(CategoryPlanService categoryPlanService) {
        this.categoryPlanService = categoryPlanService;
    }

    @GetMapping
    public List<CategoryPlan> getAllCategoryPlans() {
        return categoryPlanService.getAllCategoryPlans();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryPlan> getCategoryPlanById(@PathVariable Long id) {
        return ResponseEntity.ok(categoryPlanService.getCategoryPlanById(id));
    }

    @PostMapping
    public ResponseEntity<CategoryPlan> createCategoryPlan(
            @RequestParam Long budgetPlanId,
            @RequestParam Long categoryId,
            @RequestBody CategoryPlan categoryPlan) {
        CategoryPlan createdCategoryPlan = categoryPlanService.createCategoryPlan(budgetPlanId, categoryId, categoryPlan);
        return ResponseEntity.ok(createdCategoryPlan);
    }


    @PutMapping("/{id}")
    public ResponseEntity<CategoryPlan> updateCategoryPlan(@PathVariable Long id, @RequestBody CategoryPlan categoryDetails) {
        return ResponseEntity.ok(categoryPlanService.updateCategoryPlan(id, categoryDetails));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategoryPlan(@PathVariable Long id) {
        categoryPlanService.deleteCategoryPlan(id);
        return ResponseEntity.noContent().build();
    }
}
