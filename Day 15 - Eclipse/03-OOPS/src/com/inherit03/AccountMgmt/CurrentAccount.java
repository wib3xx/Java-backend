package com.inherit03.AccountMgmt;

public class CurrentAccount extends Account {

	int rate = 0;
	
	public int calculateInterest(int amount) {
		return amount * rate/100;
	}
	
}
