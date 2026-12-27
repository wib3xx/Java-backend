package com.inherit.Swish.DeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerName("Reddy");
		dp.setPartnerId("SW1");
		System.out.println("=================== Delivery Partner Status =================");
		dp.assignOrder();
		dp.completeOrder();
		
		BikePartner bp = new BikePartner();
		bp.setPartnerName("Shetty");
		bp.setPartnerId("SW2");
		System.out.println("\n=================== Bike Partner Status =================");
		bp.assignOrder();
		bp.completeOrder();
		double calculateBikeEarnings = bp.calculateTotalEarnings(5);
		System.out.println("Total Bike earnings: Rs."+ calculateBikeEarnings);
		
		EvPartner ev = new EvPartner();
		ev.setPartnerName("Rohit");
		ev.setPartnerId("SW3");
		System.out.println("\n=================== E-V Partner Status =================");
		ev.assignOrder();
		ev.completeOrder();
		double calcuateEvEarnings = ev.calculateTotalEarnings(5);
		System.out.println("Total EV Earnings Rs."+ calcuateEvEarnings );
		ev.greenIni();
		
	}
}
