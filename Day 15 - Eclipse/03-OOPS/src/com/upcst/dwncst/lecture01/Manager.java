package com.upcst.dwncst.lecture01;

public class Manager extends Employee{

	public static void main(String[] args) {
		Manager m1 = new Manager();   //--> Simple object created
		
		Employee e1 = new Manager();  //--> UpCasting (Parent class can refer a child class an object)
		
		Manager m2 = (Manager) new Employee();  //-->Explicit DownCasting (Child class can refer the parent class an object)
		
	}
	
}
