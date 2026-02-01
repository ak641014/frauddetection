package com.bank.frauddetection.service;

import com.bank.frauddetection.model.Transaction;
import com.bank.frauddetection.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private FraudDetectionService fraudService;

    // Create transaction
    public Transaction createTransaction(Transaction tx) {

        int risk = fraudService.calculateRisk(tx);
        String status = fraudService.detectStatus(risk);

        tx.setRiskScore(risk);
        tx.setStatus(status);
        tx.setTransactionTime(LocalDateTime.now());

        return transactionRepository.save(tx);
    }

    // All transactions
    public List<Transaction> getAll() {
        return transactionRepository.findAll();
    }

    // 🔥 FRAUD ONLY TRANSACTIONS
    public List<Transaction> getFraudTransactions() {
        return transactionRepository.findByStatus("FRAUD");
    }

}
