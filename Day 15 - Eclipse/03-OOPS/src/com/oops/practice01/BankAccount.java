package com.oops.practice01;

public class BankAccount {

	//Step1: Hide the data
	private double balance;

	//Step 2: Constructor(runs when I write 'new BankAccount(1000)')
	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	} 
	
	public void deposit(double amount) {
		if(amount > 0) {
			balance = balance + amount;
			System.out.println("Deposited Rs. "+ balance);
			
		} else {
			System.out.println("Invalid Amount");
		}
		
		
	}
	public void withdraw(double amount) {
		if(amount >0 || amount <= balance) {
			System.out.println("Withdrawn Rs. "+ amount);
			
		} else {
			System.out.println("Invalid Amount entered!");
		}
	}
	
}
