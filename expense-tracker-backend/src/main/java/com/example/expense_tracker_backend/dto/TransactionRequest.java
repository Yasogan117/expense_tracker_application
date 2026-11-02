package com.example.expense_tracker_backend.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.expense_tracker_backend.entity.Category;
import com.example.expense_tracker_backend.entity.TransactionType;

public class TransactionRequest {

    @NotNull
    private TransactionType type;

    @NotNull
    private Category category;

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal amount;

    @NotNull
    private LocalDate date;

    @Size(max = 500)
    private String note;

    public TransactionRequest() {
    }

    public TransactionRequest(TransactionType type,
                              Category category,
                              BigDecimal amount,
                              LocalDate date,
                              String note) {
        this.type = type;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.note = note;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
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

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
