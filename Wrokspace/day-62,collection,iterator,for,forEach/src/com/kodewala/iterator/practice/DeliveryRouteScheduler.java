package com.kodewala.iterator.practice;

import java.util.TreeSet;

class DeliveryRoute implements Comparable<DeliveryRoute> {

	String routeId;
	String sourceCity;
	String destinationCity;
	int estimatedDeliveryMinutes;

	public DeliveryRoute(String routeId, String sourceCity, String destinationCity, int estimatedDeliveryMinutes) {
		super();
		this.routeId = routeId;
		this.sourceCity = sourceCity;
		this.destinationCity = destinationCity;
		this.estimatedDeliveryMinutes = estimatedDeliveryMinutes;
	}

	@Override
	public int compareTo(DeliveryRoute d) {

		return Integer.compare(this.estimatedDeliveryMinutes, d.estimatedDeliveryMinutes);
	}
	
	@Override
	public String toString() {
		
		return this.routeId +" | "+ this.sourceCity +" | "+ this.destinationCity +" | "+ this.estimatedDeliveryMinutes;
	}

}

public class DeliveryRouteScheduler {

	public static void main(String[] args) {
		TreeSet<DeliveryRoute> routes = new TreeSet<>();

		routes.add(new DeliveryRoute("R101", "Mumbai", "Pune", 45));
        routes.add(new DeliveryRoute("R102", "Delhi", "Noida", 20));
        routes.add(new DeliveryRoute("R103", "Chennai", "Vellore", 60));
        routes.add(new DeliveryRoute("R104", "Bengaluru", "Hosur", 15));
        routes.add(new DeliveryRoute("R105", "Hyderabad", "Secunderabad", 35));
        routes.add(new DeliveryRoute("R106", "Pune", "Mumbai", 50));
        routes.add(new DeliveryRoute("R107", "Delhi", "Gurugram", 25));
        routes.add(new DeliveryRoute("R108", "Noida", "Ghaziabad", 40));
        
        
        for(DeliveryRoute deliveryRoute : routes) {
        		System.out.println(deliveryRoute);
        }
	}

}
