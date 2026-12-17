package com.inherit.practice05.MeeshoDeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Arjun");
		dp.setPartnerId("MSH1");
		System.out.println("------------- Delivery Partner Status --------------");
		dp.loginShift();
		dp.completeOrder();
		
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Mishra");
		bp.setPartnerId("MSH2");
		System.out.println("\n------------- Bike Partner Status --------------");
		bp.loginShift();
		bp.completeOrder();
		double bikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total Bike Partner earnings: Rs."+ bikeEarnings);
		
	
		ElectricVehiclePartner ev = new ElectricVehiclePartner();
		ev.setPartnerName("Vikram");
		ev.setPartnerId("MSH3");
		System.out.println("\n------------- EV Partner Status --------------");
		ev.loginShift();
		ev.completeOrder();
		double evPartnerEarnings = ev.calculateTotalEarnings(6);
		System.out.println("EV partner total earnings: Rs."+ evPartnerEarnings);
		ev.greenInitiative();
	}
}
