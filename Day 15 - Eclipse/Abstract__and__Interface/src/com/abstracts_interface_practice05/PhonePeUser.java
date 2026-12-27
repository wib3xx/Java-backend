package com.abstracts_interface_practice05;

public class PhonePeUser implements PaymentSystem{


	@Override
	public void transferMoney() {
		System.out.println("PhonePe: Transfering money");
		
	}

	@Override
	public void recieveMoney() {
		System.out.println("PhonePe: Recieving money");
		
	}

	@Override
	public void recieveSms() {
		System.out.println("PhonePe: Recieveing SMS ");
		
	}

	@Override
	public void recieveEmail() {
		System.out.println("PhonePe: Recieveing Email ");
		
	}

	@Override
	public void checkStatement() {
		System.out.println("PhonePe: Checking MINISTATEMENT ");
		
	}

	@Override
	public void checkBalance() {
		System.out.println("PhonePe: Checking available balance ");
		
	}

}
