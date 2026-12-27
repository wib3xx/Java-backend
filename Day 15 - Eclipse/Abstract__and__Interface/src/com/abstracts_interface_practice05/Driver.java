package com.abstracts_interface_practice05;

public class Driver {

	public static void main(String[] args) {
		GpayUser gpay = new GpayUser();
		System.out.println();
		System.out.println("==================== GPAY STATUS ===================");
		System.out.println();
		gpay.checkBalance();
		gpay.transferMoney();
		gpay.recieveMoney();
		gpay.updateEmail();
		gpay.recieveEmail();
		gpay.recieveSms();
		gpay.checkStatement();
		System.out.println();
		System.out.println();
		
		PhonePeUser phonePe = new PhonePeUser();
		System.out.println("==================== PhonePe STATUS ===================");
		System.out.println();
		phonePe.checkBalance();
		phonePe.transferMoney();
		phonePe.recieveMoney();
		//phonePe.updateEmail();
		phonePe.recieveEmail();
		phonePe.recieveSms();
		phonePe.checkStatement();
		
	}
}
