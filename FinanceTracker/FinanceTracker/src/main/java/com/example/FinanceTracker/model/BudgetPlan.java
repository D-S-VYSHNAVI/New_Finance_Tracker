package com.example.FinanceTracker.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.util.List;

@Entity
public class BudgetPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double totalAmount;
    private int month;
    private int year;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference(value = "user-budget")  // Added this to match User.budgetPlans
    private User user;

    @OneToMany(mappedBy = "budgetPlan", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference("budget-categoryPlans")
    private List<CategoryPlan> categoryPlans;

    // Constructors
    public BudgetPlan() {
    }

    public BudgetPlan(Long id, Double totalAmount, int month, int year, User user) {
        this.id = id;
        this.totalAmount = totalAmount;
        this.month = month;
        this.year = year;
        this.user = user;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public int getMonth() {
        return month;
    }

    public void setMonth(int month) {
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<CategoryPlan> getCategoryPlans() {
        return categoryPlans;
    }

    public void setCategoryPlans(List<CategoryPlan> categoryPlans) {
        this.categoryPlans = categoryPlans;
    }

    @Override
    public String toString() {
        return "BudgetPlan{" +
               "id=" + id +
               ", totalAmount=" + totalAmount +
               ", month=" + month +
               ", year=" + year +
               ", user=" + (user != null ? user.getId() : null) +
               '}';
    }
}
