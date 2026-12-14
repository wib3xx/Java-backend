package com.encaps.kotak.account;

public class User {

	public static void main(String[] args) {
		Account acc = new Account();
		acc.setBalance(10000);
		System.out.println(acc.balance);
	
		
	//	acc.balance=1000;  //User can modify his balance anytime! // Others classes can modify balance
		//System.out.println(acc.balance);  //Which means this class in not well encapsulated
	}
}
