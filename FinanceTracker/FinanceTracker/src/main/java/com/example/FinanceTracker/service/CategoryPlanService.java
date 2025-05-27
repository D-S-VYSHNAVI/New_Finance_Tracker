package com.example.FinanceTracker.service;

import com.example.FinanceTracker.exception.ResourceNotFoundException;
import com.example.FinanceTracker.model.CategoryPlan;
import com.example.FinanceTracker.model.BudgetPlan;
import com.example.FinanceTracker.model.Category;
import com.example.FinanceTracker.repository.CategoryPlanRepository;
import com.example.FinanceTracker.repository.BudgetPlanRepository;
import com.example.FinanceTracker.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryPlanService {
    private final CategoryPlanRepository categoryPlanRepository;
    private final BudgetPlanRepository budgetPlanRepository;
    private final CategoryRepository categoryRepository;

    public CategoryPlanService(CategoryPlanRepository categoryPlanRepository,
                               BudgetPlanRepository budgetPlanRepository,
                               CategoryRepository categoryRepository) {
        this.categoryPlanRepository = categoryPlanRepository;
        this.budgetPlanRepository = budgetPlanRepository;
        this.categoryRepository = categoryRepository;
    }

    public CategoryPlan getCategoryPlanById(Long id) {
        return categoryPlanRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("CategoryPlan not found with id: " + id));
    }

    public List<CategoryPlan> getAllCategoryPlans() {
        return categoryPlanRepository.findAll();
    }

    public CategoryPlan createCategoryPlan(Long budgetPlanId, Long categoryId, CategoryPlan categoryPlan) {
        BudgetPlan budgetPlan = budgetPlanRepository.findById(budgetPlanId)
            .orElseThrow(() -> new ResourceNotFoundException("BudgetPlan not found with id: " + budgetPlanId));
        Category category = categoryRepository.findById(categoryId)
            .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + categoryId));

        categoryPlan.setBudgetPlan(budgetPlan);
        categoryPlan.setCategory(category);

        return categoryPlanRepository.save(categoryPlan);
    }

    public CategoryPlan updateCategoryPlan(Long id, CategoryPlan categoryPlanDetails) {
        CategoryPlan categoryPlan = getCategoryPlanById(id);
        categoryPlan.setAllocatedAmount(categoryPlanDetails.getAllocatedAmount());
        return categoryPlanRepository.save(categoryPlan);
    }


    public void deleteCategoryPlan(Long id) {
        CategoryPlan categoryPlan = getCategoryPlanById(id);
        categoryPlanRepository.delete(categoryPlan);
    }
}
