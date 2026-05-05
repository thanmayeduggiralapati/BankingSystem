package com.bankapp.model;

public class SavingsAccount extends Account {
	private static final long serialVersionUID = 1L;
	private static final double minimum_balance = 1000;
	public SavingsAccount(long accountNumber,String holderName, double balance,int pin)
	{
		super(accountNumber, holderName, balance, pin);
	}
	
	@Override
	public boolean withdraw(double amount)
	{
		if(amount>0 && (getBalance()-amount) >= minimum_balance)
		{
			return super.withdraw(amount);
		}
		return false;
	}

}
