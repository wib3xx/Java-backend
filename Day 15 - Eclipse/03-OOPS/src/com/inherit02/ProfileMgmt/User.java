package com.inherit02.ProfileMgmt;

public class User extends UserMgmt{

	public static void main(String[] args) {
		User user = new User();
		
		System.out.println(user.type);
		System.out.println(user.location);
		user.doSomething();
	}
}
