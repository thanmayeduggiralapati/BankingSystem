package com.bankapp.store;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bankapp.model.Account;
import com.bankapp.model.Transaction;

public class FileDataStore {
	private static final String ACCOUNTS_FILE = "accounts.dat";
    private static final String TRANSACTIONS_FILE = "transactions.dat";
    
    //save accounts
    public void saveAccounts(Map<Long, Account> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ACCOUNTS_FILE))) {
            oos.writeObject(accounts);
        } catch (Exception e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }
    
    //load account
    @SuppressWarnings("unchecked")
    public Map<Long, Account> loadAccounts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ACCOUNTS_FILE))) {
            return (Map<Long, Account>) ois.readObject();
        } catch (Exception e) {
            return new HashMap<>(); // return empty if file not found
        }
    }
    
    // save transactions
    public void saveTransactions(Map<Long, List<Transaction>> txMap) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(TRANSACTIONS_FILE))) {
            oos.writeObject(txMap);
        } catch (Exception e) {
            System.out.println("Error saving transactions: " + e.getMessage());
        }
    }
    
    //load transactions
    @SuppressWarnings("unchecked")
    public Map<Long, List<Transaction>> loadTransactions() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(TRANSACTIONS_FILE))) {
            return (Map<Long, List<Transaction>>) ois.readObject();
        } catch (Exception e) {
            return new HashMap<>(); // return empty if file not found
        }
    }
	
}
