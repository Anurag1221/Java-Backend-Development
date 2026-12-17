package com.kodewala.LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {
		Set<String> set = new LinkedHashSet<String>();
		set.add("BLR");
		set.add("Dehli");
		set.add("GGN");
		set.add("AHM");
		set.add("HYD");
		set.add("CH");
		set.add("HYD");
		set.add("CH");

		System.out.println(set);

	}

}
