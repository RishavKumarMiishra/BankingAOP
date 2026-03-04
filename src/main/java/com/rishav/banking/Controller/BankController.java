package com.rishav.banking.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.rishav.banking.service.BankService;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/account")
public class BankController {

    private final BankService bankService;

    public BankController(BankService bankService) {
        this.bankService = bankService;
    }

    @PostMapping("/deposit")
    public ResponseEntity<Map<String, String>> deposit(@RequestParam int amount) {
        bankService.deposit(amount);
        return ResponseEntity.ok(Map.of("message", "Successfully deposited: " + amount));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<Map<String, String>> withdraw(@RequestParam int amount) {
        try {
            bankService.withdraw(amount);
            return ResponseEntity.ok(Map.of("message", "Successfully withdrew: " + amount));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        }
    }

    @GetMapping("/balance")
    public ResponseEntity<Map<String, Integer>> checkBalance() {
        return ResponseEntity.ok(Map.of("current_balance", bankService.getBalance()));
    }
}