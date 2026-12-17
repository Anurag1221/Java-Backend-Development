package com.kodewala.practice55;

import java.util.HashSet;

public class OrderDeduplicationEngine {

	public static void main(String[] args) {

		HashSet<String> orderIds = new HashSet<>();

		// Adding 10 unique order IDs
		orderIds.add("ORD101");
		orderIds.add("ORD102");
		orderIds.add("ORD103");
		orderIds.add("ORD104");
		orderIds.add("ORD105");
		orderIds.add("ORD106");
		orderIds.add("ORD107");
		orderIds.add("ORD108");
		orderIds.add("ORD109");
		orderIds.add("ORD110");

		// Adding 3 duplicate order IDs
		orderIds.add("ORD102");
		orderIds.add("ORD105");
		orderIds.add("ORD108");
		
		System.out.println(orderIds);
		System.out.println(orderIds.size());

	}

}
