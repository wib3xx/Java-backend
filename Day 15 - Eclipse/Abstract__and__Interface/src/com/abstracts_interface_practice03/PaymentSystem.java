/* Develop a system using interface and it should provide 5 functionalities.

Now, you should have 4-5 classes which will be implementing your interface.

Then, change the interface contract (added one more method in interface) and this
method may not be applicable for all the classes. (May be applicable for 2 classes.)

Observe the behaviors.

Conclude you finding ....

Based on your finding/observation, fix the issue/problem using default method in
interface.

Duration : 10 mins*/
package com.abstracts_interface_practice03;

public interface  PaymentSystem {  //Interface class has default abstract methods

	public  void transferMoney();
	public abstract void recieveMoney();
	public abstract void checkBalance();
	public abstract void updateMobileNumber();
	public abstract void updateEmail();
	
	public default void  retrieveMiniStatement() {             // ===> Here concrete method cannot be used except using Default keyword
		System.out.println("Checking Mini Statement!");
	}
}
