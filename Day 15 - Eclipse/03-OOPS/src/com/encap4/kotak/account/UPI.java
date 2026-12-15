package com.encap4.kotak.account;

public class UPI {

	public static void main(String[] args) {
		Account acc = new Account(10000, "Sarvagay");
		
		System.out.println("Available Balance: Rs."+ acc.checkBalance(0));
		acc.deposit(10000);
		System.out.println("Balance after deposit: Rs."+ acc.checkBalance(0));
		acc.withdraw(1000);
		System.out.println("Balance after withdraw: Rs."+acc.checkBalance(0));
		
	}
	
}
