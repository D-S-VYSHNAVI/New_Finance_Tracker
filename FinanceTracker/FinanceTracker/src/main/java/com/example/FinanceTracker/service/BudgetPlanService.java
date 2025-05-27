package com.example.FinanceTracker.service;

import com.example.FinanceTracker.exception.BadRequestException;
import com.example.FinanceTracker.exception.ResourceNotFoundException;
import com.example.FinanceTracker.model.BudgetPlan;
import com.example.FinanceTracker.model.User;
import com.example.FinanceTracker.repository.BudgetPlanRepository;
import com.example.FinanceTracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BudgetPlanService {
    private final BudgetPlanRepository budgetPlanRepository;
    private final UserRepository userRepository;

    public BudgetPlanService(BudgetPlanRepository budgetPlanRepository, UserRepository userRepository) {
        this.budgetPlanRepository = budgetPlanRepository;
        this.userRepository = userRepository;
    }

    public BudgetPlan getBudgetPlanById(Long id) {
        return budgetPlanRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Budget Plan not found with id: " + id));
    }
    public List<BudgetPlan> getAllBudgetPlans() {
        return budgetPlanRepository.findAll();
    }
    public List<BudgetPlan> getBudgetPlansByUserId(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        return user.getBudgetPlans();
    }

    public BudgetPlan createBudgetPlan(Long userId, BudgetPlan budgetPlan) {
    	if (budgetPlan.getTotalAmount() == null || budgetPlan.getTotalAmount() <= 0)  {
            throw new BadRequestException("Budget amount must be greater than zero");
        }
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
        budgetPlan.setUser(user);
        return budgetPlanRepository.save(budgetPlan);
    }

    public BudgetPlan updateBudgetPlan(Long id, BudgetPlan budgetPlanDetails) {
        BudgetPlan budgetPlan = getBudgetPlanById(id);
        if (budgetPlanDetails.getTotalAmount() <= 0) {
            throw new BadRequestException("Budget amount must be greater than zero");
        }budgetPlan.setTotalAmount(budgetPlanDetails.getTotalAmount());
        budgetPlan.setMonth(budgetPlanDetails.getMonth());
        budgetPlan.setYear(budgetPlanDetails.getYear());


        return budgetPlanRepository.save(budgetPlan);
    }

    public void deleteBudgetPlan(Long id) {
        BudgetPlan budgetPlan = getBudgetPlanById(id);
        budgetPlanRepository.delete(budgetPlan);
    }
    
}
