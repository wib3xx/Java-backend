package com.inherit.practice10.DeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
	
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Shetty");
		dp.setPartnerId("BLK1");
		System.out.println("-------------- Delivery Partner Status --------------");
		dp.assignOrder();
		dp.completedOrder();
		
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Reddy");
		bp.setPartnerId("BLK2");
		System.out.println("\n-------------- Bike Partner Status --------------");
		bp.assignOrder();
		bp.completedOrder();
		double calculateTotalBikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total bike partner earns: Rs."+ calculateTotalBikeEarnings);
		
		
		EvPartner ev = new EvPartner();
		ev.setPartnerName("Sunil");
		ev.setPartnerId("BLK3");
		System.out.println("\n-------------- E-V Partner Status --------------");
		ev.assignOrder();
		ev.completedOrder();
		double calculateTotalEvEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total Ev Bike partner earns: Rs."+ calculateTotalEvEarnings);
		ev.greenInitiative();

	}
}
