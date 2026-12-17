package com.kodewala.set.hashset55;

import java.util.HashSet;
import java.util.Set;

class Employee {

	String name;

	public Employee(String name) {
		super();
		this.name = name;
	}
	
//	@Override
//	public boolean equals(Object obj) {
//		
//		System.out.println("Employee.equals()...................");
//		Employee emp2 = (Employee) obj;
//		boolean result = emp2.name.equals(this.name);
//		return result;
//	}
	
	@Override
	public int hashCode() {
		
		int hash =  this.name.hashCode();
		return hash;
	}

}

public class Driver3 {

	public static void main(String[] args) {

		Employee e1 = new Employee("Anurag");
		Employee e2 = new Employee("Anurag");

		System.out.println(e1.equals(e2));
		System.out.println(e1.hashCode() + " " + e2.hashCode());

		Set<Employee> set = new HashSet<Employee>();
		set.add(e1);
		set.add(e2);
		
		System.out.println(set.size());

	}

}
