package com.abstracts_interface_practice06;

public interface PaymentSystem {

	public void checkBalance();
	public void transferMoney();
	public void recieveMoney();
	public abstract void smsUpdate();
	public void emailUpdate();
	public default void checkMiniStatement() {
		System.out.println("Checking mini statement");
	}
}
