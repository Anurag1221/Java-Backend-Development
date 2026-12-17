package com.kodewala.TreeHashSet;

import java.util.TreeSet;

class Employee implements Comparable<Employee> {

	@Override
	public int compareTo(Employee o) {
		// TODO Auto-generated method stub
		return 0;
	}

}

public class Driver01 {

	public static void main(String[] args) {

		TreeSet<Employee> ts = new TreeSet<Employee>();
		ts.add(new Employee());
		ts.add(new Employee());
		ts.add(new Employee());

		System.out.println(ts.size());

	}

}
