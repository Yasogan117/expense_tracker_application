package com.example.expense_tracker_backend.service;

import com.example.expense_tracker_backend.dto.MonthlyReportResponse;
import com.example.expense_tracker_backend.entity.Category;
import com.example.expense_tracker_backend.entity.Transaction;
import com.example.expense_tracker_backend.entity.TransactionType;
import com.example.expense_tracker_backend.entity.User;
import com.example.expense_tracker_backend.repository.TransactionRepository;
import com.example.expense_tracker_backend.repository.UserRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public ReportService(
            TransactionRepository transactionRepository,
            UserRepository userRepository) {

        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
    }

    public MonthlyReportResponse getMonthlyReport(
            Integer year,
            Integer month) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Authenticated user not found"));

        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(
                start.lengthOfMonth());

        List<Transaction> transactions =
                transactionRepository
                        .findByUserIdAndDateBetween(
                                user.getId(), start, end);

        BigDecimal income = BigDecimal.ZERO;
        BigDecimal expense = BigDecimal.ZERO;

        Map<Category, BigDecimal> categoryExpenses =
                new EnumMap<>(Category.class);

        for (Transaction transaction : transactions) {

            if (transaction.getType() == TransactionType.INCOME) {
                income = income.add(transaction.getAmount());
            } else if (transaction.getType() == TransactionType.EXPENSE) {
                expense = expense.add(transaction.getAmount());

                categoryExpenses.merge(
                        transaction.getCategory(),
                        transaction.getAmount(),
                        BigDecimal::add);
            }
        }

        return new MonthlyReportResponse(
                year,
                month,
                income,
                expense,
                income.subtract(expense),
                categoryExpenses);
    }
}
