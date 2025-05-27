package com.example.FinanceTracker.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class CategoryPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String categoryName;  // optional, but keep if you want

    private Double allocatedAmount;

    @ManyToOne
    @JoinColumn(name = "budget_plan_id")
    @JsonBackReference("budget-categoryPlans")
    private BudgetPlan budgetPlan;

    @ManyToOne
    @JoinColumn(name = "category_id")  // foreign key column in CategoryPlan table
    @JsonBackReference("category-categoryPlans")
    private Category category;  // <-- ADD THIS FIELD

    // Constructors
    public CategoryPlan() {}

    public CategoryPlan(Long id, String categoryName, Double allocatedAmount, BudgetPlan budgetPlan, Category category) {
        this.id = id;
        this.categoryName = categoryName;
        this.allocatedAmount = allocatedAmount;
        this.budgetPlan = budgetPlan;
        this.category = category;
    }

    // Getters and setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public Double getAllocatedAmount() { return allocatedAmount; }
    public void setAllocatedAmount(Double allocatedAmount) { this.allocatedAmount = allocatedAmount; }

    public BudgetPlan getBudgetPlan() { return budgetPlan; }
    public void setBudgetPlan(BudgetPlan budgetPlan) { this.budgetPlan = budgetPlan; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    @Override
    public String toString() {
        return "CategoryPlan{" +
                "id=" + id +
                ", categoryName='" + categoryName + '\'' +
                ", allocatedAmount=" + allocatedAmount +
                ", budgetPlanId=" + (budgetPlan != null ? budgetPlan.getId() : null) +
                ", categoryId=" + (category != null ? category.getId() : null) +
                '}';
    }
}
