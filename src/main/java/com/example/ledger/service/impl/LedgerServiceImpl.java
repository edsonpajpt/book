package com.example.ledger.service.impl;

import com.example.ledger.dto.BalanceResponse;
import com.example.ledger.dto.TransactionRequest;
import com.example.ledger.dto.TransactionResponse;
import com.example.ledger.exception.InsufficientFundsException;
import com.example.ledger.model.Transaction;
import com.example.ledger.model.TransactionType;
import com.example.ledger.repository.TransactionRepository;
import com.example.ledger.service.LedgerService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LedgerServiceImpl implements LedgerService {

    private final TransactionRepository repository;

    public LedgerServiceImpl(TransactionRepository repository) {
        this.repository = repository;
    }

    @Override
    public TransactionResponse recordTransaction(TransactionRequest request) {
        BigDecimal amount = request.getAmount();
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        if (request.getType() == TransactionType.WITHDRAW) {
            BigDecimal balance = computeBalance();
            if (balance.compareTo(amount) < 0) {
                throw new InsufficientFundsException("Insufficient funds");
            }
        }

        Transaction tx = new Transaction(request.getType(), amount, request.getDescription(), LocalDateTime.now());
        Transaction saved = repository.save(tx);
        return toResponse(saved);
    }

    @Override
    public BalanceResponse getBalance() {
        return new BalanceResponse(computeBalance());
    }

    @Override
    public List<TransactionResponse> getHistory() {
        return repository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    private BigDecimal computeBalance() {
        return repository.findAll().stream()
                .map(t -> t.getType() == TransactionType.DEPOSIT ? t.getAmount() : t.getAmount().negate())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private TransactionResponse toResponse(Transaction t) {
        return new TransactionResponse(t.getId(), t.getType(), t.getAmount(), t.getDescription(), t.getTimestamp());
    }
}
