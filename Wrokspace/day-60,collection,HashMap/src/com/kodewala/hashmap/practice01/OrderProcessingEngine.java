package com.kodewala.hashmap.practice01;

import java.rmi.Remote;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.TreeMap;

class EcommerceOrderRecord {

	String orderId;
	String customerId;
	String orderStatus;
	int priorityLevel;
	double orderAmount;

	public EcommerceOrderRecord(String orderId, String customerId, String orderStatus, int priorityLevel,
			double orderAmount) {
		super();
		this.orderId = orderId;
		this.customerId = customerId;
		this.orderStatus = orderStatus;
		this.priorityLevel = priorityLevel;
		this.orderAmount = orderAmount;
	}

	@Override
	public String toString() {

		return this.orderId + " " + this.customerId + " " + this.orderStatus + " " + this.priorityLevel + " "
				+ this.orderAmount;
	}

}

public class OrderProcessingEngine {

	public static void main(String[] args) {
		// 1. Create 10 order objects
		EcommerceOrderRecord o1 = new EcommerceOrderRecord("ORD101", "CUS501", "PLACED", 2, 2500.0);
		EcommerceOrderRecord o2 = new EcommerceOrderRecord("ORD102", "CUS502", "SHIPPED", 1, 4500.0);
		EcommerceOrderRecord o3 = new EcommerceOrderRecord("ORD103", "CUS503", "PENDING", 3, 1800.0);
		EcommerceOrderRecord o4 = new EcommerceOrderRecord("ORD104", "CUS504", "PLACED", 2, 3200.0);
		EcommerceOrderRecord o5 = new EcommerceOrderRecord("ORD105", "CUS505", "CANCELLED", 4, 5600.0);
		EcommerceOrderRecord o6 = new EcommerceOrderRecord("ORD106", "CUS506", "SHIPPED", 1, 1200.0);
		EcommerceOrderRecord o7 = new EcommerceOrderRecord("ORD107", "CUS507", "PENDING", 3, 7800.0);
		EcommerceOrderRecord o8 = new EcommerceOrderRecord("ORD108", "CUS508", "DELIVERED", 2, 2100.0);
		EcommerceOrderRecord o9 = new EcommerceOrderRecord("ORD109", "CUS509", "PLACED", 4, 3900.0);
		EcommerceOrderRecord o10 = new EcommerceOrderRecord("ORD110", "CUS510", "SHIPPED", 1, 6400.0);

		// 2. Store orders in HashMap using orderId as key
		HashMap<String, EcommerceOrderRecord> hashMap = new HashMap<String, EcommerceOrderRecord>();
		hashMap.put(o1.orderId, o1);
		hashMap.put(o2.orderId, o2);
		hashMap.put(o3.orderId, o3);
		hashMap.put(o4.orderId, o4);
		hashMap.put(o5.orderId, o5);
		hashMap.put(o6.orderId, o6);
		hashMap.put(o7.orderId, o7);
		hashMap.put(o8.orderId, o8);
		hashMap.put(o9.orderId, o9);
		hashMap.put(o10.orderId, o10);

		System.out.println("========== HASHMAP ==========");
		System.out.println(hashMap);

		// update order
		System.out.println();
		EcommerceOrderRecord order1 = hashMap.get("ORD107");

		if (order1 != null) {
			order1.orderStatus = "SHIPPED";
		}

		System.out.println("========== update order ==========");
		System.out.println(hashMap.get("ORD107"));

		// 3. Store orders in LinkedHashMap to preserve arrival order
		LinkedHashMap<String, EcommerceOrderRecord> linkedMap = new LinkedHashMap<String, EcommerceOrderRecord>();
		linkedMap.put(o1.orderId, o1);
		linkedMap.put(o2.orderId, o2);
		linkedMap.put(o3.orderId, o3);
		linkedMap.put(o4.orderId, o4);
		linkedMap.put(o5.orderId, o5);
		linkedMap.put(o6.orderId, o6);
		linkedMap.put(o7.orderId, o7);
		linkedMap.put(o8.orderId, o8);
		linkedMap.put(o9.orderId, o9);
		linkedMap.put(o10.orderId, o10);

		System.out.println("\n========== LINKEDHASHMAP ==========");
		System.out.println(linkedMap);

		// 4. Store orders in TreeMap using priorityLevel as key
		TreeMap<Integer, List<EcommerceOrderRecord>> treeMap = new TreeMap<Integer, List<EcommerceOrderRecord>>();
//		treeMap.put(o1.orderId, o1);
//		treeMap.put(o2.orderId, o2);
//		treeMap.put(o3.orderId, o3);
//		treeMap.put(o4.orderId, o4);
//		treeMap.put(o5.orderId, o5);
//		treeMap.put(o6.orderId, o6);
//		treeMap.put(o7.orderId, o7);
//		treeMap.put(o8.orderId, o8);
//		treeMap.put(o9.orderId, o9);
//		treeMap.put(o10.orderId, o10);

		System.out.println(treeMap);

		EcommerceOrderRecord[] orders = { o1, o2, o3, o4, o5, o6, o7, o8, o9, o10 };

		for (EcommerceOrderRecord order : orders) {

			treeMap.putIfAbsent(order.priorityLevel, new ArrayList<>());

			treeMap.get(order.priorityLevel).add(order);

		}

		System.out.println("\n========== TREEMAP ==========");
		System.out.println(treeMap);

		// Search for an order using its ID
		System.out.println();
		EcommerceOrderRecord order2 = hashMap.get("ORD108");

		System.out.println("\n========== Order Using its ID ==========");
		if (order2 != null) {
			System.out.println("Order Found!");
			System.out.println(order2);
		} else {
			System.out.println("Order Not Found!");
		}

		// Display orders in their original arrival order.
		System.out.println();
		System.out.println(hashMap);

		// Display orders in ascending priority order.
		System.out.println();
		System.out.println(treeMap);

		// Find the highest and lowest priority levels.
		System.out.println();
		if (!treeMap.isEmpty()) {

			System.out.println("Lowest Priority: " + treeMap.firstKey());
			System.out.println("Highest  Priority: " + treeMap.lastKey());
		}

		// Remove cancelled orders from all three Maps.
		System.out.println();
		// hashMap
		Iterator<Entry<String, EcommerceOrderRecord>> itr1 = hashMap.entrySet().iterator();

		while (itr1.hasNext()) {

			Entry<String, EcommerceOrderRecord> entry = itr1.next();

			if (entry.getValue().orderStatus.equalsIgnoreCase("CANCELLED")) {
				itr1.remove();
			}
		}

		// LinkedHashMap
		Iterator<Entry<String, EcommerceOrderRecord>> itr2 = linkedMap.entrySet().iterator();

		while (itr2.hasNext()) {

			Entry<String, EcommerceOrderRecord> entry = itr2.next();

			if (entry.getValue().orderStatus.equalsIgnoreCase("CANCELLED")) {
				itr2.remove();
			}
		}

		// TreeMap
		Iterator<Entry<Integer, List<EcommerceOrderRecord>>> itr3 = treeMap.entrySet().iterator();

		while (itr3.hasNext()) {

			Entry<Integer, List<EcommerceOrderRecord>> entry = itr3.next();

			List<EcommerceOrderRecord> orderList = entry.getValue();

			orderList.removeIf(order -> order.orderStatus.equalsIgnoreCase("CANCELLED"));

			// Remove priority key if its list becomes empty
			if (orderList.isEmpty()) {
				itr3.remove();
			}

		}
		
		//Count how many orders are in PROCESSING status.
		System.out.println("hashMap count order PENDING");
		
		//HashMap
		int count = 0;
		for(EcommerceOrderRecord order5: hashMap.values()) {
			
			if(order5.orderStatus.equalsIgnoreCase("PENDING")) {
				count++;
			}
		}
		System.out.println(count);
		
		
		//LinkedHashMap
		System.out.println("LinkedHashMap count order PENDING");
		for(EcommerceOrderRecord order6: linkedMap.values()) {
			
			if(order6.orderStatus.equalsIgnoreCase("PENDING")) {
				count++;
			}
		}
		System.out.println(count);
		
		//TreeMap
		System.out.println("TreeMap count order PENDING");
		for (List<EcommerceOrderRecord> orderList : treeMap.values()) {

		    for (EcommerceOrderRecord order : orderList) {

		        if (order.orderStatus.equalsIgnoreCase("PROCESSING")) {
		            count++;
		        }
		    }
		}
		System.out.println(count);
		
		//all maps prints
		System.out.println("All maps");
		
		System.out.println("hashMap = " +hashMap);
		System.out.println("linkedMap = " + linkedMap);
		System.out.println("treeMap = " + treeMap);
		

	}

}
