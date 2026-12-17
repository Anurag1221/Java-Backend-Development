package com.kodewala.LinkedHashSet.pracice;

import java.util.LinkedHashSet;
import java.util.Set;

public class RecentlyVisitedLocations {

	public static void main(String[] args) {
		Set<String> cities = new LinkedHashSet<String>();
		cities.add("Bangalore");
		cities.add("Mumbai");
		cities.add("Delhi");
		cities.add("Pune");
		cities.add("Hyderabad");
		cities.add("Chennai");
		cities.add("Kolkata");
		cities.add("Mumbai");
		cities.add("Delhi");
		cities.add("Bangalore");

		// 4. Print cities in insertion order
		System.out.println("Recently Visited Cities: " + cities);

		// 5. Check whether Bangalore exists
		System.out.println("Bangalore Exists: " + cities.contains("Bangalore"));

		// 6. Remove one city
		cities.remove("Mumbai");

		// Print updated set
		System.out.println("Updated Cities: " + cities);
	}

}
