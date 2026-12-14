package com.encaps2.sbi.atm;

public class Account {

	private int balance;
	private String name;
	

	public Account(int balance, String name) {
		super();
		this.balance = balance;
		this.name = name;
	}

	public void deposit(int amount) {
		if(amount >0) {
			balance = amount + balance;
			}
		}
		
	public void withdraw(int amount) {
		balance = balance - amount;
	}
	
	public int checkBalance(int amount) {
		return balance;
	}
}
