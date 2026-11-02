package com.example.expense_tracker_backend.dto;


import java.math.BigDecimal;

import com.example.expense_tracker_backend.entity.Category;

public class BudgetResponse {

    private Long id;
    private Category category;
    private BigDecimal amount;
    private BigDecimal spent;
    private BigDecimal remaining;
    private Integer year;
    private Integer month;

    public BudgetResponse() {
    }

    public BudgetResponse(Long id, Category category,
                          BigDecimal amount, BigDecimal spent,
                          BigDecimal remaining,
                          Integer year, Integer month) {
        this.id = id;
        this.category = category;
        this.amount = amount;
        this.spent = spent;
        this.remaining = remaining;
        this.year = year;
        this.month = month;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public BigDecimal getSpent() {
        return spent;
    }

    public void setSpent(BigDecimal spent) {
        this.spent = spent;
    }

    public BigDecimal getRemaining() {
        return remaining;
    }

    public void setRemaining(BigDecimal remaining) {
        this.remaining = remaining;
    }

    public Integer getYear() {
        return year;
    }

    public void setYear(Integer year) {
        this.year = year;
    }

    public Integer getMonth() {
        return month;
    }

    public void setMonth(Integer month) {
        this.month = month;
    }
}
