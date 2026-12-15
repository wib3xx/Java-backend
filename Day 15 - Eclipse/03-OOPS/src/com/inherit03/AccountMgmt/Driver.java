package com.inherit03.AccountMgmt;

public class Driver {

	public static void main(String[] args) {
		Account acc = new Account();
		System.out.println("Account Update: ");
		acc.approveAccount();
		
		SavingAccount savingAccount = new SavingAccount();
		System.out.println("Savings Account Update: ");
		savingAccount.openAccount();
		savingAccount.approveAccount();
		System.out.println("Interest Details: ");
		int interest = savingAccount.calculateInterest(1000);
		System.out.println("Interest earned: Rs. "+interest);
		
		CurrentAccount currentAccount = new CurrentAccount();
		System.out.println("Current Account Update: ");
		currentAccount.approveAccount();
		currentAccount.openAccount();
		currentAccount.calculateInterest(1000);
		int interest1 = currentAccount.calculateInterest(1000);
		System.out.println("Interest earned in Current Account: "+ interest1);
		
		PremiumAccount premiumAccount = new PremiumAccount();
		System.out.println("Premium Account Update: ");
		premiumAccount.approveAccount();
		premiumAccount.openAccount();
		premiumAccount.freeAirportLoungePass();
	}
}
