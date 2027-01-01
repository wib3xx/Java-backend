package com.abstracts_interface_practice08;

public interface PaymentSystem {

	public abstract void checkBalance();
	public void transferMoney();
	public void recieveMoney();
	public default void withdrawMoney() {
		
	}
	public void sendSms();
	public void sendEmail();
	public void checkStatement();
	
	public  default void checkMiniStatement() {
		
	}
	
}
