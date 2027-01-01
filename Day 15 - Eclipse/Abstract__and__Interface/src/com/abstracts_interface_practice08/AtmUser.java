package com.abstracts_interface_practice08;

public class AtmUser implements PaymentSystem{

	@Override
	public void checkBalance() {
		System.out.println("Checking available balance at ATM");
		
	}

	@Override
	public void transferMoney() {
		System.out.println("Tranferring Money via ATM");
		
	}

	@Override
	public void recieveMoney() {
		System.out.println("Recieving Money via ATM Card number");
		
	}
	
	@Override
    public  void withdrawMoney() {
		System.out.println("Withdrawing Money from ATM");
	}


	@Override
	public void sendSms() {
		System.out.println("Sending SMS for ATM Txn");
		
	}

	@Override
	public void sendEmail() {
		System.out.println("Senign Email for ATM Txn");
		
	}

	@Override
	public void checkStatement() {
		System.out.println("Checking ATM Txns Statement");
		
	}
	
	@Override
	public void checkMiniStatement() {
		System.out.println("Cheking Mini Statement via ATM");
	}

}
