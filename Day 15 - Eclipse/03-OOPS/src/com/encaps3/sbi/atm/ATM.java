package com.encaps3.sbi.atm;

public class ATM {

	public static void main(String[] args) {
		Account acc = new Account(1000, "Sarvagay Sanmotra");
		
		System.out.println("Available Balance: Rs."+ acc.checkBalance(0));
		acc.deposit(1000);
		System.out.println("Balance after Deposit: Rs."+acc.checkBalance(0));
		
		acc.withdraw(100);
		System.out.println("Balance after withdraw: Rs."+acc.checkBalance(0));
		System.out.println("Available Balance: Rs."+ acc.checkBalance(0));
	}
}
