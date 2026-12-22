package com.mthd.OverRid.OverLoad.Delivery.PolyRevision;

public class Driver {

	public static void main(String[] args) {
		Delivery del = new ExpressDelivery();
		del.estimateTime("Bengaluru", "Mumbai");

		Delivery del2 = new SameDayDelivery();
		del2.estimateTime("Jammu ", "Srinagar");
	}
}
