
package com.example.expense_tracker_backend.repository;

import com.example.expense_tracker_backend.entity.Transaction;
import com.example.expense_tracker_backend.entity.TransactionType;
import com.example.expense_tracker_backend.entity.Category;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TransactionRepository
        extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserIdOrderByDateDesc(Long userId);

    Optional<Transaction> findByIdAndUserId(
            Long id, Long userId);

    List<Transaction> findByUserIdAndType(
            Long userId, TransactionType type);

    List<Transaction> findByUserIdAndDateBetween(
            Long userId,
            LocalDate startDate,
            LocalDate endDate);

    List<Transaction> findByUserIdAndCategoryAndDateBetween(
            Long userId,
            Category category,
            LocalDate startDate,
            LocalDate endDate);

    List<Transaction> findByUserIdAndTypeAndDateBetween(
            Long userId,
            TransactionType type,
            LocalDate startDate,
            LocalDate endDate);

    List<Transaction> findByUserIdAndTypeAndCategoryAndDateBetween(
            Long userId,
            TransactionType type,
            Category category,
            LocalDate startDate,
            LocalDate endDate);
}
