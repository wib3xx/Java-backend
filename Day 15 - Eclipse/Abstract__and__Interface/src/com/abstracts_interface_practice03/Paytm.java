package com.abstracts_interface_practice03;

public class Paytm implements PaymentSystem{

	@Override
	public void transferMoney() {
		System.out.println("Transfering Money from Paytm");
		
	}

	@Override
	public void recieveMoney() {
		System.out.println("Recieving money on Paytm");
		
	}

	@Override
	public void checkBalance() {
		System.out.println("Checking money on Paytm");
		
	}

	@Override
	public void updateMobileNumber() {
		System.out.println("Updating mobile number from Paytm");
		
	}

	@Override
	public void updateEmail() {
		System.out.println("Updating Email from Paytm");
		
		
	}
	
	
}
