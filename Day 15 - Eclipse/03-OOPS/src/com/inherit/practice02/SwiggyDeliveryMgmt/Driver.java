package com.inherit.practice02.SwiggyDeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setName("Vijay");
		dp.setPartnerId("SWG1");
		System.out.println("----------- Delivery Partner Status -----------");
		dp.loginShift();
		dp.completeOrder();
		
		BikePartner bp = new BikePartner();
		bp.setName("Mohit");
		bp.setPartnerId("SWG2");
		System.out.println("\n----------- Bike Partner Status -----------");
		bp.loginShift();
		bp.completeOrder();
		double bikeEarnings = bp.calculatetotalEarnings(5);
		System.out.println("Bike Earnings: Rs."+ bikeEarnings);
		
		ElectricVehiclePartner ev = new ElectricVehiclePartner();
		ev.setName("Reddy");
		ev.setPartnerId("SWG3");
		System.out.println("\n----------- EV Partner Status -----------");
		ev.loginShift();
		ev.completeOrder();
		double evEarnings = ev.calculatetotalEarnings(5);
		System.out.println("EV Partner total Earnings: Rs."+ evEarnings);
		ev.greenBonus();
		
	}
}
