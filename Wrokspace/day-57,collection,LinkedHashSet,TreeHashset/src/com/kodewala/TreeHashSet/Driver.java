package com.kodewala.TreeHashSet;

import java.util.Set;
import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) {
		Set<String> set = new TreeSet<String>();
		set.add("Bangalore");
		set.add("Chhanai");
		set.add("Nagpur");
		set.add("Indore");
		set.add("Pune");
		set.add("Mumbai");
		// zero --> same
		// -ve --> first one is smaller
		// +ve --> first one is large
		System.out.println(set);

	}

}
