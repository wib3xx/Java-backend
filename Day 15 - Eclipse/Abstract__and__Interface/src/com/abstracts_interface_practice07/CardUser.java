package com.abstracts_interface_practice07;

public class CardUser implements PaymentSystem {

	@Override
	public void checkBalance() {
		System.out.println("Checking Balance via Card");
	}

	@Override
	public void sendTxn() {
		System.out.println("Initiating txn via card");

	}

	@Override
	public void recieveTxn() {
		System.out.println("Recieving Txn via card");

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

	@Override
	public void checkMiniStatement() {
		System.out.println("Checking Mini Statement in ATM");
	}

}
