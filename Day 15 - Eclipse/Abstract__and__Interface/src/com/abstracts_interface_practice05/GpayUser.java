package com.abstracts_interface_practice05;

public class GpayUser implements PaymentSystem {

	@Override
	public void transferMoney() {
		System.out.println("GPAY: Transfering money");
		
	}

	@Override
	public void recieveMoney() {
		System.out.println("GPAY: Recieving money");
		
	}

	@Override
	public void recieveSms() {
		System.out.println("GPAY: Recieveing SMS ");
		
	}

	@Override
	public void recieveEmail() {
		System.out.println("GPAY: Recieveing Email ");
		
	}

	@Override
	public void checkStatement() {
		System.out.println("GPAY: Checking MINISTATEMENT ");
		
	}

	@Override
	public void checkBalance() {
		System.out.println("GPAY: Checking available balance ");
		
	}
	
}
