package com.abstracts_interface_practice06;

public class PhonePeUser implements PaymentSystem{

	@Override
	public void checkBalance() {
		System.out.println("PhonePe: Checking balance");
		
	}

	@Override
	public void transferMoney() {
    System.out.println("PhonePe: Transferring Money");		
	}

	@Override
	public void recieveMoney() {
	    System.out.println("PhonePe: Recieveing Money");		
		
	}

	@Override
	public void smsUpdate() {
	    System.out.println("PhonePe: Updating via SMS");		
		
	}

	@Override
	public void emailUpdate() {
	    System.out.println("PhonePe: Updating via email");		
		
	}
}
