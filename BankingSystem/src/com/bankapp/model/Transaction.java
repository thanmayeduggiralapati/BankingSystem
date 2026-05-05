package com.bankapp.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Transaction implements Serializable{
	private static final long serialVersionUID = 1L;
	
	private long transactionId;
	private long accountNumber;
	private String type;
	private double amount;
	private LocalDateTime timestamp;
	
	public Transaction(long transactionId, long accountNumber, String type, double amount)
	{
		this.transactionId = transactionId;
		this.accountNumber = accountNumber;
		this.type = type;
		this.amount = amount;
		this.timestamp = LocalDateTime.now();
	}
	public long getTransactionId()
	{
		return transactionId;
	}
	public long getAccountNumber()
	{
		return accountNumber;
	}
	public String getType()
	{
		return type;
	}
	public double getAmount()
	{
		return amount;
	}
	public LocalDateTime getTimestamp()
	{
		return timestamp;
	}
	
	@Override
	public String toString()
	{
		return "Transaction ID: " + transactionId +
	               ", Type: " + type +
	               ", Amount: " + amount +
	               ", Time: " + timestamp;
	}
}
