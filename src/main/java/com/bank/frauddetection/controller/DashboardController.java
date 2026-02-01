package com.bank.frauddetection.controller;

import com.bank.frauddetection.model.Transaction;
import com.bank.frauddetection.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class DashboardController {

    @Autowired
    private TransactionService transactionService;

    // Dashboard page
    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("transactions",
                transactionService.getAll());
        return "dashboard";
    }

    // 🔥 FRONTEND API (form submit)
    @PostMapping("/transaction/create")
    public String createTransaction(
            @ModelAttribute Transaction transaction) {

        transactionService.createTransaction(transaction);

        // redirect to dashboard
        return "redirect:/";
    }

    // Fraud report page
    @GetMapping("/fraud/report")
    public String fraudReport(Model model) {
        model.addAttribute("transactions",
                transactionService.getFraudTransactions());
        return "fraud-report";
    }
}
