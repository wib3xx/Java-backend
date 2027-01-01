package com.abstracts_interface_practice08;

public class UpiUser implements PaymentSystem{

	@Override
	public void checkBalance() {
		System.out.println("Checking available balance in GPAY");
		
	}

	@Override
	public void transferMoney() {
		System.out.println("Tranferring Money via GPY UPI");
		
	}

	@Override
	public void recieveMoney() {
		System.out.println("Recieving Money via GPY UPI");
		
	}


	@Override
	public void sendSms() {
		System.out.println("Sending SMS for UPI Txn");
		
	}

	@Override
	public void sendEmail() {
		System.out.println("Senign Email for UPI Txn");
		
	}

	@Override
	public void checkStatement() {
		System.out.println("Checking UPI Txns Statement");
		
	}

	

}
