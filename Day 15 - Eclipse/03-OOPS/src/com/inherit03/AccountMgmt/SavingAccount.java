package com.inherit03.AccountMgmt;

public class SavingAccount extends Account {

	int rate = 5;
	
	public int calculateInterest(int amount) {
		return amount*rate/100;
	}
	
	
	
}
