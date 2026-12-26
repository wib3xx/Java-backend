package com.abstracts_interface_practice03;

public class Driver {

	public static void main(String[] args) {
		GPayUser gpay = new GPayUser();
		System.out.println("========================= GPAY Functionalities =========================");
		gpay.checkBalance();
		gpay.recieveMoney();
		gpay.transferMoney();
		gpay.updateEmail();
		gpay.updateMobileNumber();
		
		PhonePe phonePe = new PhonePe();
		System.out.println("\n========================= PhonePe Functionalities =========================");
		phonePe.checkBalance();
		phonePe.recieveMoney();
		phonePe.transferMoney();
		phonePe.updateEmail();
		phonePe.updateMobileNumber();
		
		Paytm paytm = new Paytm();
		System.out.println("\n========================= Paytm Functionalities =========================");
		paytm.checkBalance();
		paytm.recieveMoney();
		paytm.transferMoney();
		paytm.updateEmail();
		paytm.updateMobileNumber();
		paytm.retrieveMiniStatement();   //default method used here(concrete body)
		
	}
}
