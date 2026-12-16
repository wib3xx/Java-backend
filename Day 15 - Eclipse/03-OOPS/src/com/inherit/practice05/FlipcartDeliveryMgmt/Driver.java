package com.inherit.practice05.FlipcartDeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Prish");
		dp.setPartnerId("Flip1");
		System.out.println("--------------- Delivery Partner Status ---------------");
		dp.assignment();
		dp.completeOrder();
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Nitin");
		bp.setPartnerId("Flip2");
		System.out.println("\n--------------- Bike Partner Status ---------------");
		bp.assignment();
		bp.completeOrder();
		double totalBikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total Bike Earnings: Rs."+ totalBikeEarnings);

		ElectricVehiclePartner ev = new ElectricVehiclePartner();
		ev.setPartnerName("Kiran");
		ev.setPartnerId("FLIP3");
		System.out.println("\n--------------- E-V Partner Status ---------------");
		ev.assignment();
		ev.completeOrder();
		double totalEvEarnigs = ev.calculateTotalEarnings(5);
		System.out.println("Total EV earnings: Rs."+ totalEvEarnigs );
		ev.greenInitiative();
	}
}
