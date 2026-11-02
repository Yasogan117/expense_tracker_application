package com.example.expense_tracker_backend.controller;

import com.example.expense_tracker_backend.dto.BudgetRequest;
import com.example.expense_tracker_backend.dto.BudgetResponse;
import com.example.expense_tracker_backend.service.BudgetService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Validated
@RestController
@RequestMapping("/api/budgets")
public class BudgetController {

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @PostMapping
    public ResponseEntity<BudgetResponse> create(
            @Valid @RequestBody BudgetRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(budgetService.create(request));
    }

    @GetMapping
    public List<BudgetResponse> getAll() {
        return budgetService.getAll();
    }

    @GetMapping("/monthly")
    public List<BudgetResponse> getMonthly(
            @RequestParam @Min(2000) @Max(2100) Integer year,
            @RequestParam @Min(1) @Max(12) Integer month) {

        return budgetService.getMonthly(year, month);
    }

    @PutMapping("/{id}")
    public BudgetResponse update(
            @PathVariable Long id,
            @Valid @RequestBody BudgetRequest request) {

        return budgetService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {

        budgetService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
