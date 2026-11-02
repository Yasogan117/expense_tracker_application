package com.example.expense_tracker_backend.service;

import com.example.expense_tracker_backend.dto.BudgetRequest;
import com.example.expense_tracker_backend.dto.BudgetResponse;
import com.example.expense_tracker_backend.entity.Budget;
import com.example.expense_tracker_backend.entity.Transaction;
import com.example.expense_tracker_backend.entity.TransactionType;
import com.example.expense_tracker_backend.entity.User;
import com.example.expense_tracker_backend.repository.BudgetRepository;
import com.example.expense_tracker_backend.repository.TransactionRepository;
import com.example.expense_tracker_backend.repository.UserRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public BudgetService(
            BudgetRepository budgetRepository,
            TransactionRepository transactionRepository,
            UserRepository userRepository) {

        this.budgetRepository = budgetRepository;
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    private User currentUser() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Authenticated user not found"));
    }

    public BudgetResponse create(BudgetRequest request) {

        User user = currentUser();

        boolean exists =
                budgetRepository
                        .existsByUserIdAndCategoryAndYearAndMonth(
                                user.getId(),
                                request.getCategory(),
                                request.getYear(),
                                request.getMonth());

        if (exists) {
            throw new IllegalArgumentException(
                    "Budget already exists for this category and month");
        }

        Budget budget = new Budget();

        budget.setUser(user);
        budget.setCategory(request.getCategory());
        budget.setAmount(request.getAmount());
        budget.setYear(request.getYear());
        budget.setMonth(request.getMonth());

        return toResponse(budgetRepository.save(budget));
    }

    public List<BudgetResponse> getAll() {

        User user = currentUser();

        return budgetRepository.findByUserId(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<BudgetResponse> getMonthly(
            Integer year,
            Integer month) {

        User user = currentUser();

        return budgetRepository
                .findByUserIdAndYearAndMonth(
                        user.getId(), year, month)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public BudgetResponse update(
            Long id,
            BudgetRequest request) {

        User user = currentUser();

        Budget budget = budgetRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Budget not found"));

        budgetRepository
                .findByUserIdAndCategoryAndYearAndMonth(
                        user.getId(),
                        request.getCategory(),
                        request.getYear(),
                        request.getMonth())
                .ifPresent(existing -> {
                    if (!existing.getId().equals(id)) {
                        throw new IllegalArgumentException(
                                "Another budget already exists for this category and month");
                    }
                });

        budget.setCategory(request.getCategory());
        budget.setAmount(request.getAmount());
        budget.setYear(request.getYear());
        budget.setMonth(request.getMonth());

        return toResponse(budgetRepository.save(budget));
    }

    public void delete(Long id) {

        User user = currentUser();

        Budget budget = budgetRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Budget not found"));

        budgetRepository.delete(budget);
    }

    private BudgetResponse toResponse(Budget budget) {

        LocalDate start = LocalDate.of(
                budget.getYear(),
                budget.getMonth(),
                1);

        LocalDate end = start.withDayOfMonth(
                start.lengthOfMonth());

        List<Transaction> expenses =
                transactionRepository
                        .findByUserIdAndTypeAndCategoryAndDateBetween(
                                budget.getUser().getId(),
                                TransactionType.EXPENSE,
                                budget.getCategory(),
                                start,
                                end);

        BigDecimal spent = expenses.stream()
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal remaining =
                budget.getAmount().subtract(spent);

        return new BudgetResponse(
                budget.getId(),
                budget.getCategory(),
                budget.getAmount(),
                spent,
                remaining,
                budget.getYear(),
                budget.getMonth());
    }
}
