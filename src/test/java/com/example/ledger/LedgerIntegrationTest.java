package com.example.ledger;

import com.example.ledger.dto.BalanceResponse;
import com.example.ledger.dto.TransactionRequest;
import com.example.ledger.model.TransactionType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class LedgerIntegrationTest {

    @Autowired
    private TestRestTemplate rest;

    @Test
    public void depositWithdrawAndBalance() {
        TransactionRequest deposit = new TransactionRequest(TransactionType.DEPOSIT, new BigDecimal("100.00"), "initial deposit");
        ResponseEntity<String> dResp = rest.postForEntity("/api/transactions", new HttpEntity<>(deposit), String.class);
        Assertions.assertEquals(201, dResp.getStatusCodeValue());

        TransactionRequest withdraw = new TransactionRequest(TransactionType.WITHDRAW, new BigDecimal("40.00"), "buy");
        ResponseEntity<String> wResp = rest.postForEntity("/api/transactions", new HttpEntity<>(withdraw), String.class);
        Assertions.assertEquals(201, wResp.getStatusCodeValue());

        ResponseEntity<BalanceResponse> bResp = rest.getForEntity("/api/balance", BalanceResponse.class);
        Assertions.assertEquals(200, bResp.getStatusCodeValue());
        Assertions.assertNotNull(bResp.getBody());
        Assertions.assertEquals(0, new BigDecimal("60.00").compareTo(bResp.getBody().getBalance()));
    }
}
