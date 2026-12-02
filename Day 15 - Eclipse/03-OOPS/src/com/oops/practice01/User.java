package com.oops.practice01;

public class User {

	public static void main(String[] args) {
		BankAccount acc = new BankAccount();
		acc.deposit(500);
		acc.withdraw(200);
		System.out.println("Final Balance: "+ acc.getBalance());
		
	}
}
