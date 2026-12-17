package com.kodewala.set.hashset56;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {
		
		Customer c1 = new Customer("Anurag", "Ramtekkar", "anurag@gmail.com");
		Customer c2 = new Customer("Rahul", "Sharma", "rahul@gmail.com");
		Customer c3 = new Customer("Anurag", "Ramtekkar", "anurag@gmail.com");
		Customer c4 = new Customer("Priya", "Verma", "priya@gmail.com");
		Customer c5 = new Customer("Amit", "Patel", "amit@gmail.com");
		Customer c6 = new Customer("Sneha", "Joshi", "sneha@gmail.com");
		Customer c7 = new Customer("Rahul", "Sharma", "rahul@gmail.com");
		Customer c8 = new Customer("Neha", "Gupta", "neha@gmail.com");
		Customer c9 = new Customer("Vikram", "Singh", "vikram@gmail.com");
		
		
		System.out.println(c1.equals(c3) + " " + c1.hashCode() + " " + c3.hashCode());
		
		Set<Customer> set = new HashSet<Customer>();
		set.add(c1);
		set.add(c2);
		set.add(c3);
		set.add(c4);
		set.add(c5);
		set.add(c6);
		set.add(c7);
		set.add(c8);
		set.add(c9);
		
		System.out.println(set.size());

	}

}
