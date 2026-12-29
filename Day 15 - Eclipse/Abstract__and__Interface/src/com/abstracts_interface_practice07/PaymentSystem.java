package com.abstracts_interface_practice07;

public interface PaymentSystem {

	public void checkBalance();
	public void sendTxn();
	public void recieveTxn();
	public abstract void checkStatement();
	public void sendSms();
	public void sendEmail();
	
	public default void checkMiniStatement() {
		System.out.println("Checking Mini Statement");
	}
}
