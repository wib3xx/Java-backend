package com.encaps2.sbi.atm;
//Understanding Encapsulation : Deposit, withdraw, checking balance
public class ATM {

	public static void main(String[] args) {
		Account acc = new Account(1000, "Sarvagay Sanmotra");
		System.out.println("Checking Balance: Rs."+ acc.checkBalance(0));
		
		acc.deposit(1000);
		System.out.println("Balance after deposit: Rs."+acc.checkBalance(0) );
		
		acc.withdraw(2000);
		System.out.println("Ballance after withdraw: Rs."+ acc.checkBalance(0));
	}
	
}
