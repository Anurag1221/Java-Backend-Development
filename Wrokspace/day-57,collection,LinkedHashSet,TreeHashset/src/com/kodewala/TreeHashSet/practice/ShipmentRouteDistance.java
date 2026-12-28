package com.kodewala.TreeHashSet.practice;

import java.util.TreeSet;

class RouteDistance implements Comparable<RouteDistance> {

	String routeId;
	String sourceCity;
	String destinationCity;
	double distanceKm;

	public RouteDistance(String routeId, String sourceCity, String destinationCity, double distanceKm) {
		super();
		this.routeId = routeId;
		this.sourceCity = sourceCity;
		this.destinationCity = destinationCity;
		this.distanceKm = distanceKm;
	}

	@Override
	public int compareTo(RouteDistance s) {

		int result = Double.compare(this.distanceKm, s.distanceKm);

	    if (result == 0) {
	        return this.routeId.compareTo(s.routeId);
	    }

	    return result;
	}

	@Override
	public String toString() {

		return this.routeId + " " + this.sourceCity + " " + this.destinationCity + " " + this.distanceKm;
	}

}

public class ShipmentRouteDistance {

	public static void main(String[] args) {

		RouteDistance r1 = new RouteDistance("RT101", "Bangalore", "Chennai", 346.5);
		RouteDistance r2 = new RouteDistance("RT102", "Mumbai", "Pune", 148.2);
		RouteDistance r3 = new RouteDistance("RT103", "Delhi", "Jaipur", 281.0);
		RouteDistance r4 = new RouteDistance("RT104", "Bhopal", "Indore", 195.8);
		RouteDistance r5 = new RouteDistance("RT105", "Nagpur", "Balaghat", 250.4);
		RouteDistance r6 = new RouteDistance("RT106", "Hyderabad", "Vijayawada", 274.6);
		RouteDistance r7 = new RouteDistance("RT107", "Kolkata", "Patna", 583.0);
		RouteDistance r8 = new RouteDistance("RT108", "Bangalore", "Mysore", 144.0);
		//duplicate distance
		RouteDistance r9 = new RouteDistance("RT109", "Indore", "Balaghat", 250.4);
		
		TreeSet<RouteDistance> route = new TreeSet<RouteDistance>();
		route.add(r1);
		route.add(r2);
		route.add(r3);
		route.add(r4);
		route.add(r5);
		route.add(r6);
		route.add(r7);
		route.add(r8);
		route.add(r9);
		
		for(RouteDistance r: route) {
			System.out.println(r);
		}
		
		System.out.println();
		System.out.println(route.size());
		System.out.println(route.first());
		System.out.println(route.last());
		
	}

}
