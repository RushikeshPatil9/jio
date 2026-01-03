package com.velocity.hdfc;

public class Test {

	public static void main(String[] args) {
		Customer customer = new Customer();
		customer.firstName = "Vikas";
		customer.middleName = "m";
		customer.lastName = "Tiwari";
		customer.city = "Pune";
		customer.mobileNumber = 8073532965L;
		
		//customer.panCard = "BDAG6612C";

		System.out.println("My customer details are " + customer);
		
		/* Note : Why we didnt Added Pancard variable to parent class directly 
		 * 1. This could increase the testing scope
		 * 2. Possibility to introduce new bugs to application.
		 * 3. It Might break the integration.
		 * 
		 */
		
		
		Customer2 customer2 = new Customer2();
		customer2.firstName = "Mohan";
		customer2.middleName = "m";
		customer2.lastName = "Patil";
		customer2.city = "Mumbai";
		customer2.mobileNumber = 80735367965L;
		customer2.pancard = "BQAPB5512C";
		
		System.out.println("My customer details are " + customer2);
		
		/*
		 * Creating a new Class to add the new feature 
		 * 1. Limited Testing scope for class
		 * 2. Only new bugs due to this class only.
		 * 3. No code duplication.
		 */

	}

}
