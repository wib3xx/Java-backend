package com.inherit.practice05.InstamartDeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Reddy");
		dp.setPartnerId("INST1");
		System.out.println(" -------------- Delivery Partner Status -------------");
		dp.assignShift();
		dp.completeOrder();
		
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Vinay");
		bp.setPartnerId("INST2");
		System.out.println(" \n-------------- Bike Partner Status -------------");
		bp.assignShift();
		bp.completeOrder();
		double bikeTotalEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Bike partner total Earnings: Rs."+ bikeTotalEarnings);
		
		ElectricVehiclePartner ev = new ElectricVehiclePartner();
		ev.setPartnerName("Raka");
		ev.setPartnerId("INST3");
		System.out.println(" \n-------------- E-V Partner Status -------------");
		ev.assignShift();
		ev.completeOrder();
		double evPartnerTotalEarnings = ev.calculateTotalEarnings(5);
		System.out.println("E-V Partner total Earnings: Rs."+ evPartnerTotalEarnings);
		ev.greenInitiative();
		
	}
}
