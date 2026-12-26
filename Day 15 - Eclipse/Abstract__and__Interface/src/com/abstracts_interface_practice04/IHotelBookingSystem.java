package com.abstracts_interface_practice04;

public interface IHotelBookingSystem {

	public void doBooking();
	public void cancelBooking();
	public abstract void changeBooking();
	public void updateEmail();
	public void updatePhone();
	public default void iniRefund() {
		System.out.println("Refund");      //==> Default keyword for using concrete method
	}
	
	
}
