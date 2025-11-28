package com.example.ledger.service;

import com.example.ledger.dto.BalanceResponse;
import com.example.ledger.dto.TransactionRequest;
import com.example.ledger.dto.TransactionResponse;
import java.util.List;

public interface LedgerService {
    TransactionResponse recordTransaction(TransactionRequest request);
    BalanceResponse getBalance();
    List<TransactionResponse> getHistory();
}
