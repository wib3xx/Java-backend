package com.abstracts_interface_practice06;

public class Driver {

	public static void main(String[] args) {
		GPayUser gpayuser = new GPayUser();
		System.out.println();
		System.out.println("===================== GPAY STATUS =====================");
		System.out.println();
		gpayuser.checkBalance();
		gpayuser.recieveMoney();
		gpayuser.transferMoney();
		gpayuser.smsUpdate();
		gpayuser.emailUpdate();
		gpayuser.checkMiniStatement();
		
		PhonePeUser phonePe = new PhonePeUser();
		System.out.println();
		System.out.println("===================== PhonePe STATUS =====================");
		System.out.println();
		phonePe.checkBalance();
		phonePe.recieveMoney();
		phonePe.transferMoney();
		phonePe.smsUpdate();
		phonePe.emailUpdate();
	}
}
