package com.encaps.kotak.account;

public class Account {

	public int balance;

	public int getBalance() {      //get used for read the data
		return balance;
	}

	public void setBalance(int balance) { //set used to modify data
		//Using getters and setters for modification
		if(balance > 0) {
			
			this.balance = balance;
		
		}
			
	}
	
}
