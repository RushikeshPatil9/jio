package com.velocity.hdfc;

public class Customer {
	String firstName;
	String lastName;
	String middleName;

	String city;

	long mobileNumber;
	
	//String panCard; 

	@Override
	public String toString() {
		return "Customer [firstName=" + firstName + ", lastName=" + lastName + ", middleName=" + middleName + ", city="
				+ city + ", mobileNumber=" + mobileNumber + "]";
	}
}
