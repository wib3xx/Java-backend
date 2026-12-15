package com.inherit.practice01.DeliveryMgmt;

public class Driver {

	public static void main(String[] args) {
		DeliveryPartner dp = new DeliveryPartner();
		dp.setPartnerId("BLK0001");
		dp.setName("Ayush Vermani");
		System.out.println("--------- Delivery Partner Status --------");
		dp.loginShift();
		dp.completeOrder();
		
		BikePartner bp = new BikePartner();
		bp.setName("Mohit Arora");
		bp.setPartnerId("BLK0002");
		System.out.println("\n---------- Bike Partner Status ----------");
		bp.loginShift();
		bp.completeOrder();
		double bikeEarnings = bp.calculateTotalEarning(5);
		System.out.println("Bike earnings: Rs. "+ bikeEarnings);
		
		
		
		ElectricBikePartner ev = new ElectricBikePartner();
		ev.setName("Vishal Verma");
		ev.setPartnerId("BLK0003");
		System.out.println("\n---------- EV Bike Partner Status ----------");
		ev.loginShift();
		ev.completeOrder();
		double evBikeEarnings = bp.calculateTotalEarning(5);
		System.out.println("EV Bike earning: Rs."+ evBikeEarnings);
		ev.greenBonus();
		
	
	}

	
}
