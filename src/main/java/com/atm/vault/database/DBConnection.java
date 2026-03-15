package com.atm.vault.database;

import com.atm.vault.model.Account;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * A simple in-memory database connection.
 *
 * In a real system this would manage JDBC connections and queries.
 * Here it is just a store used by ATMService for demo purposes.
 */
public class DBConnection {
    private final Map<String, Account> accounts = new HashMap<>();

    public DBConnection() {
        // Seed with a few sample accounts.
        accounts.put("123456", new Account("123456", "1111", 1000.00));
        accounts.put("987654", new Account("987654", "2222", 250.50));
    }

    public Optional<Account> findAccount(String accountNumber) {
        return Optional.ofNullable(accounts.get(accountNumber));
    }

    public void saveAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
    }
}
