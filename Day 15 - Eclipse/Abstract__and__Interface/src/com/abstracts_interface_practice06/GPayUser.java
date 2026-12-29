package com.abstracts_interface_practice06;

public class GPayUser implements PaymentSystem{

	@Override
	public void checkBalance() {
		System.out.println("GPay: Checking balance");
		
	}

	@Override
	public void transferMoney() {
    System.out.println("GPay: Transferring Money");		
	}

	@Override
	public void recieveMoney() {
	    System.out.println("GPay: Recieveing Money");		
		
	}

	@Override
	public void smsUpdate() {
	    System.out.println("GPay: Updating via SMS");		
		
	}

	@Override
	public void emailUpdate() {
	    System.out.println("GPay: Updating via email");		
		
	}

}
