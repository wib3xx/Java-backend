package com.abstracts_interface_practice07;

public class UPIuser implements PaymentSystem{

	@Override
	public void checkBalance() {
		System.out.println("Checking Balance via UPI");
	}

	@Override
	public void sendTxn() {
		System.out.println("Initiating txn via UPI");

	}

	@Override
	public void recieveTxn() {
		System.out.println("Recieving Txn via UPI");

	}

	@Override
	public void checkStatement() {
		System.out.println("Checking bank statement");

	}

	@Override
	public void sendSms() {
		System.out.println("Sending SMS");

	}

	@Override
	public void sendEmail() {
		System.out.println("Sending email");

	}

	
}
