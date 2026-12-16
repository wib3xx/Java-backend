package com.inherit.practice04.ToingDeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		
		dp.setName("Aaryan");
		dp.setPartnerId("TOING1");
		System.out.println("-------------- Delivery Partner Status ---------------");
		dp.loginShift();
		dp.completeOrder();
	
		BikePartner bp = new BikePartner();
		bp.setName("Choudhary");
		bp.setPartnerId("TOING2");
		System.out.println("\n-------------- Bike Partner Status ---------------");
		bp.loginShift();
		bp.completeOrder();
		double bikeTotalEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total Bike Delivery Partner Earnings Rs."+ bikeTotalEarnings);

		ElectricVehiclePartner ev = new ElectricVehiclePartner();
		ev.setName("Raja");
		ev.setPartnerId("TOING3");
		System.out.println("\n-------------- EV Partner Status ---------------");
		ev.loginShift();
		ev.completeOrder();
		double evTotalEarnings = ev.calculateTotalEarnings(6);
		System.out.println("EV Partner total delivery Earnings Rs."+ evTotalEarnings);
		ev.greenEco();
		
	}
}
