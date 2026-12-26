package com.abstracts_interface_practice02;

public  abstract class OrderMgmt {

	abstract void placeOrder();
	abstract void editOrder();
	abstract void confirmOrder();
	
	public void getOrderStatus() {
		System.out.println("Getting Order Status");
	}
	
	
}





//Place order,  edit order, confirm order   --> Abstract methods
//get Order Status --> normal method

//child classes - retail , premium, reseller 