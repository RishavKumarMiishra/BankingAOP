package com.rishav.banking.service;

import com.rishav.banking.annotation.TrackExecution;
import org.springframework.stereotype.Service;

@Service
public class BankService {

    private int accountBalance = 0;

    @TrackExecution
    public void deposit(int amount) {
        if (amount > 0) {
            this.accountBalance += amount;
        }
    }

    @TrackExecution
    public void withdraw(int amount) {
        if (amount > this.accountBalance) {
            throw new IllegalArgumentException("Transaction failed: Insufficient funds.");
        }
        this.accountBalance -= amount;
    }

    public int getBalance() {
        return this.accountBalance;
    }
}
