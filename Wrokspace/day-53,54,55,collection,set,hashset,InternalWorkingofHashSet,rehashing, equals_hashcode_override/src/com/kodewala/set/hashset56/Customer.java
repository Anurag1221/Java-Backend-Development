package com.kodewala.set.hashset56;

public class Customer {

	String firstName;
	String lastName;
	String email;

	public Customer(String firstName, String lastName, String email) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}
	
	@Override
	public boolean equals(Object obj) {
		
		Customer customer = (Customer) obj;
		
		return customer.firstName.equals(this.firstName) && customer.lastName.equals(this.lastName) && customer.email.equals(this.email);
	}
	
	@Override
	public int hashCode() {
		
		return this.firstName.hashCode() + this.lastName.hashCode() + this.email.hashCode();
	}

}
