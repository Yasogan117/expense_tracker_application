package com.example.expense_tracker_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.expense_tracker_backend.entity.Budget;
import com.example.expense_tracker_backend.entity.Category;

import java.util.List;
import java.util.Optional;

@Repository
public interface BudgetRepository
        extends JpaRepository<Budget, Long> {

    List<Budget> findByUserId(
            Long userId
    );

    List<Budget> findByUserIdAndYearAndMonth(
            Long userId,
            Integer year,
            Integer month
    );

    Optional<Budget> findByIdAndUserId(
            Long id,
            Long userId
    );

    Optional<Budget>
    findByUserIdAndCategoryAndYearAndMonth(
            Long userId,
            Category category,
            Integer year,
            Integer month
    );

    boolean existsByUserIdAndCategoryAndYearAndMonth(
            Long userId,
            Category category,
            Integer year,
            Integer month
    );
}
