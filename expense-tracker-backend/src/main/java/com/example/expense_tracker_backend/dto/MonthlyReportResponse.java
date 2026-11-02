package com.example.expense_tracker_backend.dto;


import java.math.BigDecimal;
import java.util.Map;

import com.example.expense_tracker_backend.entity.Category;

public class MonthlyReportResponse {

    private Integer year;
    private Integer month;
    private BigDecimal totalIncome;
    private BigDecimal totalExpense;
    private BigDecimal savings;
    private Map<Category, BigDecimal> categoryExpenses;

    public MonthlyReportResponse() {
    }

    public MonthlyReportResponse(
            Integer year,
            Integer month,
            BigDecimal totalIncome,
            BigDecimal totalExpense,
            BigDecimal savings,
            Map<Category, BigDecimal> categoryExpenses) {

        this.year = year;
        this.month = month;
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.savings = savings;
        this.categoryExpenses = categoryExpenses;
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

    public BigDecimal getTotalIncome() {
        return totalIncome;
    }

    public void setTotalIncome(BigDecimal totalIncome) {
        this.totalIncome = totalIncome;
    }

    public BigDecimal getTotalExpense() {
        return totalExpense;
    }

    public void setTotalExpense(BigDecimal totalExpense) {
        this.totalExpense = totalExpense;
    }

    public BigDecimal getSavings() {
        return savings;
    }

    public void setSavings(BigDecimal savings) {
        this.savings = savings;
    }

    public Map<Category, BigDecimal> getCategoryExpenses() {
        return categoryExpenses;
    }

    public void setCategoryExpenses(
            Map<Category, BigDecimal> categoryExpenses) {
        this.categoryExpenses = categoryExpenses;
    }
}
