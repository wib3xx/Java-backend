package com.abstracts_interface_practice04;

public class MakeMyTripUser implements IHotelBookingSystem{

	@Override
	public void doBooking() {
		System.out.println("Booking with MakeMyTrip");
		
	}

	@Override
	public void cancelBooking() {
		System.out.println("Cancelling Booking from MakeMyTrip");
		
	}

	@Override
	public void changeBooking() {
		System.out.println("Changing booking");
		
	}

	@Override
	public void updateEmail() {
		System.out.println("Updating email");
		
	}

	@Override
	public void updatePhone() {
		System.out.println("Updating Phone");
		
	}

	@Override
	public void iniRefund() {
		System.out.println("Initiating Refund");
		
	}
}
