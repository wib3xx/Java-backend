package com.inherit02.Products;

public class Products extends ProductsMgmt {

	public static void main(String[] args) {
		ProductsMgmt acc = new ProductsMgmt();
		acc.doSomething();
		
		System.out.println(acc.type1);
		System.out.println(acc.type2);
		System.out.println(acc.type3);
		
	}
}
