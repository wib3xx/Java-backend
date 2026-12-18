package com.inherit.practice05.ZeptoDeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		ZeptoDeliveryPartner dp = new ZeptoDeliveryPartner();
		dp.setPartnerName("Reddy");
		dp.setPartnerId("Zepto1");
		System.out.println(" ---------------- Zepto Delivery Partner Status --------------");
		dp.shiftAlloted();
		dp.completeOrder();
		

		BikePartner bp = new BikePartner();
		bp.setPartnerName("Vikram");
		bp.setPartnerId("Zepto2");
		System.out.println(" \n---------------- Bike Partner Status --------------");
		bp.shiftAlloted();
		bp.completeOrder();
		double calculateBikeEarnings = bp.calculateTotalEarnings(2);
		System.out.println("Bike Partner total Earnings: Rs."+ calculateBikeEarnings);

		ElectricVehiclePartner ev = new ElectricVehiclePartner();
		ev.setPartnerName("Ravi");
		ev.setPartnerId("Zepto3");
		System.out.println(" \n---------------- Bike Partner Status --------------");
		ev.shiftAlloted();
		ev.completeOrder();
		double calculateEvEarnings = ev.calculateTotalEarnings(5);
		System.out.println("E-V Partner total Earnings: Rs."+ calculateEvEarnings);
	}
}
