package com.abstracts_interface_practice02;

public class Driver {

	public static void main(String[] args) {
		RetailUser ru = new RetailUser();
		System.out.println("=========== Retail User Status ==========");
		ru.placeOrder();
		ru.editOrder();
		ru.confirmOrder();
		
		ru.getOrderStatus();
		
		PremiumUser pu = new PremiumUser();
		System.out.println("\n============ Premium User Status ============");

		pu.placeOrder();
		pu.editOrder();
		pu.confirmOrder();
		pu.getOrderStatus();
		
		
		ResellerUser ru2 = new ResellerUser();
		System.out.println("\n============ Reseller User Status ============");

		ru.placeOrder();
		ru.editOrder();
		ru.confirmOrder();
		ru2.getOrderStatus();
	}
}
