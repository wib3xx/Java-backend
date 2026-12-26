package com.abstracts_interface_practice03;

public class PhonePe implements PaymentSystem{

	@Override
	public void transferMoney() {
		System.out.println("Transfering Money from PhonePe");
		
	}

	@Override
	public void recieveMoney() {
		System.out.println("Recieving money on PhonePe");
		
	}

	@Override
	public void checkBalance() {
		System.out.println("Checking money on PhonePe");
		
	}

	@Override
	public void updateMobileNumber() {
		System.out.println("Updating mobile number from PhonePe");
		
	}

	@Override
	public void updateEmail() {
		System.out.println("Updating Email from PhonePe");
		
	}

}
