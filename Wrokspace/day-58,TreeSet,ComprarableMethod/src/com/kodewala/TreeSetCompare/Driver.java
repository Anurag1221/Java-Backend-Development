package com.kodewala.TreeSetCompare;

import java.util.Set;
import java.util.TreeSet;

public class Driver {

	public static void main(String[] args) {
		Set<String> set = new TreeSet<String>();
		set.add("Bangalore");
		set.add("mumbai");
		set.add("Mysore");
		set.add("Dehli");
		set.add("DDN");
		set.add("Mysore");
		
		System.out.println(set);
		System.out.println("mumbai".compareTo("Bangalore")); // 43
		System.out.println("Bangalore".compareTo("mumbai")); //-43
		System.out.println("mumbai".compareTo("mumbai")); //0

	}

}
