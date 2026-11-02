package com.example.expense_tracker_backend.dto;


import jakarta.validation.constraints.*;
import java.math.BigDecimal;

import com.example.expense_tracker_backend.entity.Category;

public class BudgetRequest {

    @NotNull
    private Category category;

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal amount;

    @NotNull
    @Min(2000)
    @Max(2100)
    private Integer year;

    @NotNull
    @Min(1)
    @Max(12)
    private Integer month;

    public BudgetRequest() {
    }

    public BudgetRequest(Category category, BigDecimal amount,
                         Integer year, Integer month) {
        this.category = category;
        this.amount = amount;
        this.year = year;
        this.month = month;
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
