package com.inherit03.AccountMgmt;

public class Account {

	int balance;
	String name;
	String branchCode;
	
	public void openAccount() {
		System.out.println("Applied for opening Account");
		
	}
	
	public void closeAccount() {
		System.out.println("Applied for closing Account");
	}
	
	public void approveAccount() {
		System.out.println("Reviewing account for approval");
	}
	
}
