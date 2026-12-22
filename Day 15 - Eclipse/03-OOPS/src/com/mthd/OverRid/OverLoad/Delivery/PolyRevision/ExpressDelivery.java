package com.mthd.OverRid.OverLoad.Delivery.PolyRevision;

public class ExpressDelivery extends Delivery{

	public void estimateTime(String src, String dest) {
		System.out.println("ExpressDelivery.estimateTime");
	}
}
