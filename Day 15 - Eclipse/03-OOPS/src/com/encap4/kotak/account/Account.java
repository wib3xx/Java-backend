package com.encap4.kotak.account;

public class Account {

	private int balance;
	public Account(int balance, String name) {
		super();
		this.balance = balance;
		this.name = name;
	}
	private String name;
	
	public void deposit(int amount) {
		if(amount > 0) {
			balance = balance + amount;
		}
	}
	
	public void withdraw(int amount) {
		if(amount <= balance ) {}
		balance = balance - amount;
	}
	
	public int checkBalance(int amount) {
		return balance;
	}
	
}
