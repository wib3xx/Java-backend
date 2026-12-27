package com.abstracts_interface_practice05;

public interface PaymentSystem {

	public void transferMoney();
	public void recieveMoney();
	
	public void recieveSms();
	public void recieveEmail();
	
	public void checkStatement();
	public void checkBalance();
	
	public default void updateEmail() {
		System.out.println("Updating Email!");
	}
}
