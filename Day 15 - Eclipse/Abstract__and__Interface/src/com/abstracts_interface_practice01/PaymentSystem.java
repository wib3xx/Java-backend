package com.abstracts_interface_practice01;

public abstract class PaymentSystem {

	public abstract void doTxn();
	public abstract void suspendTxn();
	
	public void sendSms() {
		System.out.println("Sending SMS");
	}
}



class UPIpayment extends PaymentSystem {
	
	public void doTxn() {
		System.out.println("Doing TXN");
	}
	
	public void suspendTxn() {
		System.out.println("Suspending TXN");
	}
	
	
}
 

