package com.paymentProcessing.icicibank;

public class Driver {

	public static void main(String[] args) {
		
		PaymentProcessor processor = new PaymentProcessor();
		UPIpayment upiPay = new UPIpayment();
		CardPayment cp = new CardPayment();
		
		processor.processPayment(upiPay);
		processor.processPayment(cp);
		
	}
}
