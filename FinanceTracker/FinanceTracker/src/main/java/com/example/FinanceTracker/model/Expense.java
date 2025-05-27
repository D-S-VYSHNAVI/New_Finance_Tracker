package com.example.FinanceTracker.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    private String description;

    private LocalDate date;  // The date of the expense

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonBackReference(value = "user-expenses")  // Changed to plural to match User.expenses
    private User user;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // Constructors
    public Expense() {
    }

    public Expense(Long id, Double amount, String description, LocalDate date, User user, Category category) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.user = user;
        this.category = category;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    // toString
    @Override
    public String toString() {
        return "Expense{" +
               "id=" + id +
               ", amount=" + amount +
               ", description='" + description + '\'' +
               ", date=" + date +
               ", user=" + (user != null ? user.getId() : null) +
               ", category=" + (category != null ? category.getName() : null) +
               '}';
    }
}
