package com.encaps2.PhonePe;

public class UPI {

	public static void main(String[] args) {
		Account acc = new Account(10000, "Sarvagay Sanmotra");
		
		
		System.out.println("=============== PhonePe UPI ==============");
		System.out.println("Account Holder: "+ acc.name);
		
		System.out.println("Available Balance: Rs."+ acc.checkBalance(0));
		
		acc.withdraw(1000);
		System.out.println("Available Balance after withdraw: Rs."+ acc.checkBalance(0));
		
		acc.deposit(10000);
		System.out.println("Available Balance after Deposit: Rs."+ acc.checkBalance(0));
		
		System.out.println("Available Balance: Rs."+ acc.checkBalance(0));
		
	}
}
