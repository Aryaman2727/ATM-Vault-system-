package com.atm.vault.service;

import com.atm.vault.database.DBConnection;
import com.atm.vault.model.Account;

import java.util.Optional;

/**
 * Handles business logic for ATM operations (PIN auth, balance check, deposit, withdrawal).
 */
public class ATMService {
    private final DBConnection db;

    public ATMService(DBConnection db) {
        this.db = db;
    }

    public boolean authenticate(String accountNumber, String pin) {
        return db.findAccount(accountNumber)
                .map(account -> account.getPin().equals(pin))
                .orElse(false);
    }

    public Optional<Double> checkBalance(String accountNumber) {
        return db.findAccount(accountNumber).map(Account::getBalance);
    }

    public boolean deposit(String accountNumber, double amount) {
        Optional<Account> accountOpt = db.findAccount(accountNumber);
        if (accountOpt.isEmpty()) {
            return false;
        }

        Account account = accountOpt.get();
        account.deposit(amount);
        db.saveAccount(account);
        return true;
    }

    public boolean withdraw(String accountNumber, double amount) {
        Optional<Account> accountOpt = db.findAccount(accountNumber);
        if (accountOpt.isEmpty()) {
            return false;
        }

        Account account = accountOpt.get();
        try {
            account.withdraw(amount);
            db.saveAccount(account);
            return true;
        } catch (IllegalStateException | IllegalArgumentException e) {
            return false;
        }
    }
}
