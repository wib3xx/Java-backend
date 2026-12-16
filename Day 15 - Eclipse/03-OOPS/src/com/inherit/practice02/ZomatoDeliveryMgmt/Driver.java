package com.inherit.practice02.ZomatoDeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Ketan");
		dp.setPartnerId("ZOM1");
		System.out.println("--------------- Delivery Partner Status --------------");
		dp.loginShift();
		dp.completedOrder();
		
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Vikram");
		bp.setPartnerId("ZOM2");
		System.out.println("\n--------------- Bike Partner Status --------------");
		bp.loginShift();
		bp.completedOrder();
		double bikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total Bike delivery earnings: Rs."+ bikeEarnings);
		
		
		ElectricVehiclePartner ev = new ElectricVehiclePartner();
		ev.setPartnerName("Param");
		ev.setPartnerId("ZOM3");
		System.out.println("\n---------------EV  Partner Status --------------");
		ev.loginShift();
		ev.completedOrder();
		double evEarnings = ev.calculateTotalEarnings(5);
		System.out.println("EV Delivery Earnings: Rs."+ evEarnings);
		ev.greenBonus();
	}
}
