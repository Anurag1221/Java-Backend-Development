package com.kodewala.map;

import java.util.Map.Entry;
import java.util.TreeMap;

class Emp implements Comparable<Emp> {
	String empName;
	String empID;

	public Emp(String empName, String empID) {
		super();
		this.empName = empName;
		this.empID = empID;
	}

	@Override
	public int compareTo(Emp o) {
		return this.empName.compareTo(o.empName);
	}

}

public class Employee {

	public static void main(String[] args) {
		Emp e1 = new Emp("Anurag", "EMP101");
		Emp e2 = new Emp("Rahul", "EMP102");
		Emp e3 = new Emp("Amit", "EMP103");
		Emp e4 = new Emp("Priya", "EMP104");
		Emp e5 = new Emp("Sneha", "EMP105");

		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put(e1.empName, e1.empID);
		map.put(e2.empName, e2.empID);
		map.put(e3.empName, e3.empID);
		map.put(e4.empName, e4.empID);
		map.put(e5.empName, e5.empID);

		for (Entry<String, String> entry : map.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());
		}
	}

}
