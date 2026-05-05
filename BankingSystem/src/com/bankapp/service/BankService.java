package com.bankapp.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bankapp.exception.AccountNotFoundException;
import com.bankapp.exception.InvalidInputException;
import com.bankapp.model.Account;
import com.bankapp.model.SavingsAccount;
import com.bankapp.model.Transaction;
import com.bankapp.store.FileDataStore;

public class BankService {
    private Map<Long, Account> accounts;
    private Map<Long, List<Transaction>> transactions;

    private long nextAccountNumber = 1001;
    private long nextTransactionId = 1;
    private final FileDataStore store = new FileDataStore();

    public BankService() {
        accounts = store.loadAccounts();
        transactions = store.loadTransactions();

        if (accounts == null) accounts = new HashMap<>();
        if (transactions == null) transactions = new HashMap<>();

        for (Long accNo : accounts.keySet()) {
            if (accNo >= nextAccountNumber) nextAccountNumber = accNo + 1;
        }

        for (List<Transaction> list : transactions.values()) {
            for (Transaction t : list) {
                if (t.getTransactionId() >= nextTransactionId) nextTransactionId = t.getTransactionId() + 1;
            }
        }
    }

    private void saveAll() {
        store.saveAccounts(accounts);
        store.saveTransactions(transactions);
    }

    public long createSavingsAccount(String holderName, double initialDeposit, int pin) {
        // Input validation
        if (holderName == null || holderName.trim().isEmpty()) {
            throw new InvalidInputException("Name cannot be empty.");
        }
        if (initialDeposit < 1000) {
            throw new InvalidInputException("Initial deposit must be at least 1000 (minimum balance requirement).");
        }
        if (String.valueOf(pin).length() != 4) {
            throw new InvalidInputException("PIN must be exactly 4 digits.");
        }

        long accNo = nextAccountNumber++;
        Account acc = new SavingsAccount(accNo, holderName.trim(), initialDeposit, pin);

        accounts.put(accNo, acc);
        transactions.put(accNo, new ArrayList<>());

        addTransaction(accNo, "DEPOSIT", initialDeposit);
        saveAll();
        return accNo;
    }

    public boolean authenticate(long accountNumber, int pin) {
        Account acc = accounts.get(accountNumber);
        return acc != null && acc.validatePin(pin);
    }

    public double getBalance(long accountNumber) {
        return getAccount(accountNumber).getBalance();
    }

    public void deposit(long accountNumber, double amount) {
        if (amount <= 0) throw new InvalidInputException("Deposit amount must be greater than zero.");
        Account acc = getAccount(accountNumber);
        acc.deposit(amount);
        addTransaction(accountNumber, "DEPOSIT", amount);
        saveAll();
    }

    public boolean withdraw(long accountNumber, double amount) {
        if (amount <= 0) throw new InvalidInputException("Withdrawal amount must be greater than zero.");
        Account acc = getAccount(accountNumber);
        boolean ok = acc.withdraw(amount);
        if (ok) {
            addTransaction(accountNumber, "WITHDRAW", amount);
            saveAll();
        }
        return ok;
    }

    public boolean transfer(long fromAccount, long toAccount, double amount) {
        if (amount <= 0) throw new InvalidInputException("Transfer amount must be greater than zero.");
        if (fromAccount == toAccount) throw new InvalidInputException("Cannot transfer to the same account.");

        Account from = getAccount(fromAccount);
        Account to = getAccount(toAccount);

        boolean withdrawn = from.withdraw(amount);
        if (!withdrawn) return false;

        to.deposit(amount);
        addTransaction(fromAccount, "TRANSFER_OUT", amount);
        addTransaction(toAccount, "TRANSFER_IN", amount);
        saveAll();
        return true;
    }

    public List<Transaction> getTransactions(long accountNumber) {
        getAccount(accountNumber);
        return new ArrayList<>(transactions.get(accountNumber));
    }

    private void addTransaction(long accountNumber, String type, double amount) {
        List<Transaction> list = transactions.get(accountNumber);
        if (list == null) {
            list = new ArrayList<>();
            transactions.put(accountNumber, list);
        }
        list.add(new Transaction(nextTransactionId++, accountNumber, type, amount));
    }

    private Account getAccount(long accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc == null) throw new AccountNotFoundException(accountNumber);
        return acc;
    }
}
