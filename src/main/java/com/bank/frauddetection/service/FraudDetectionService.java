
package com.bank.frauddetection.service;

import com.bank.frauddetection.model.Transaction;
import org.springframework.stereotype.Service;

@Service
public class FraudDetectionService {

    public int calculateRisk(Transaction tx) {

        int score = 0;

        if (tx.getAmount() > 50000) {
            score += 50;
        }

        if ("FOREIGN".equalsIgnoreCase(tx.getLocation())) {
            score += 30;
        }

        return score;
    }

    public String detectStatus(int score) {
        if (score >= 70) return "FRAUD";
        if (score >= 40) return "SUSPICIOUS";
        return "NORMAL";
    }
}

