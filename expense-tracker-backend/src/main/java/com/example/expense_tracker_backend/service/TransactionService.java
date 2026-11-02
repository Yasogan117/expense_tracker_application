package com.example.expense_tracker_backend.service;

import com.example.expense_tracker_backend.dto.TransactionRequest;
import com.example.expense_tracker_backend.dto.TransactionResponse;
import com.example.expense_tracker_backend.entity.Transaction;
import com.example.expense_tracker_backend.entity.User;
import com.example.expense_tracker_backend.repository.TransactionRepository;
import com.example.expense_tracker_backend.repository.UserRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            UserRepository userRepository) {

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

    public TransactionResponse create(TransactionRequest request) {

        Transaction transaction = new Transaction();

        transaction.setUser(currentUser());
        applyRequest(transaction, request);

        return toResponse(transactionRepository.save(transaction));
    }

    public List<TransactionResponse> getAll() {

        User user = currentUser();

        return transactionRepository
                .findByUserIdOrderByDateDesc(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public TransactionResponse getById(Long id) {

        User user = currentUser();

        Transaction transaction = transactionRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Transaction not found"));

        return toResponse(transaction);
    }

    public TransactionResponse update(
            Long id,
            TransactionRequest request) {

        User user = currentUser();

        Transaction transaction = transactionRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Transaction not found"));

        applyRequest(transaction, request);

        return toResponse(transactionRepository.save(transaction));
    }

    public void delete(Long id) {

        User user = currentUser();

        Transaction transaction = transactionRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Transaction not found"));

        transactionRepository.delete(transaction);
    }

    private void applyRequest(
            Transaction transaction,
            TransactionRequest request) {

        transaction.setType(request.getType());
        transaction.setCategory(request.getCategory());
        transaction.setAmount(request.getAmount());
        transaction.setDate(request.getDate());
        transaction.setNote(request.getNote());
    }

    private TransactionResponse toResponse(Transaction transaction) {

        return new TransactionResponse(
                transaction.getId(),
                transaction.getType(),
                transaction.getCategory(),
                transaction.getAmount(),
                transaction.getDate(),
                transaction.getNote());
    }
}
