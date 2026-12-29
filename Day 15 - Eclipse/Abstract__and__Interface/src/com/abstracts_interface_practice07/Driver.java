package com.abstracts_interface_practice07;

public class Driver {

	public static void main(String[] args) {
		CardUser card = new CardUser();
		System.out.println();
		System.out.println("=================== Card user status =================");
		System.out.println();
		card.checkBalance();
		card.sendTxn();
		card.recieveTxn();
		card.checkStatement();
		card.sendSms();
		card.sendEmail();
		card.checkMiniStatement();
		System.out.println();
		
		UPIuser upi = new UPIuser();
		System.out.println();
		System.out.println("=================== UPI user status =================");
		System.out.println();
		upi.checkBalance();
		upi.sendTxn();
		upi.recieveTxn();
		upi.checkStatement();
		upi.sendSms();
		upi.sendEmail();
		System.out.println();
	}
}
