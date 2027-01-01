package com.abstracts_interface_practice08;

public class Driver {

	public static void main(String[] args) {
		UpiUser upi = new UpiUser();
		System.out.println();
		System.out.println("----------------------------- UPI Status ---------------------------");
		System.out.println();
		upi.checkBalance();
		upi.recieveMoney();
		upi.transferMoney();
		upi.sendEmail();
		upi.sendSms();
		upi.checkStatement();
		
		AtmUser atm = new AtmUser();
		System.out.println();
		System.out.println("----------------------------- ATM Status ---------------------------");
		System.out.println();
		atm.checkBalance();
		atm.recieveMoney();
		atm.transferMoney();
		atm.withdrawMoney();
		atm.sendEmail();
		atm.sendSms();
		atm.checkStatement();
		atm.checkMiniStatement();
	}
}
