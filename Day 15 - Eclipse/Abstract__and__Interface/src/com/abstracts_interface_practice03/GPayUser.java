package com.abstracts_interface_practice03;

public class GPayUser implements PaymentSystem {

	@Override
	public void transferMoney() {
		System.out.println("Transfering Money from GPAY");
		
	}

	@Override
	public void recieveMoney() {
		System.out.println("Recieving money on GPAY");
		
	}

	@Override
	public void checkBalance() {
		System.out.println("Checking money on GPAY");
		
	}

	@Override
	public void updateMobileNumber() {
		System.out.println("Updating mobile number from GPAY");
		
	}

	@Override
	public void updateEmail() {
		System.out.println("Updating Email from GPAY");
		
	}

	
}
