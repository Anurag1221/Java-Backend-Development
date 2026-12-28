package com.kodewala.TreeHashSet.practice;

import java.util.TreeSet;

class LatencyRecord implements Comparable<LatencyRecord> {

	String dataCenterId;
	String region;
	long latencyMillis;
	String serviceName;

	public LatencyRecord(String dataCenterId, String region, long latencyMillis, String serviceName) {
		super();
		this.dataCenterId = dataCenterId;
		this.region = region;
		this.latencyMillis = latencyMillis;
		this.serviceName = serviceName;
	}

	@Override
	public int compareTo(LatencyRecord l) {

		int result = Long.compare(this.latencyMillis, l.latencyMillis);

		if (result == 0) {
			return this.dataCenterId.compareTo(l.dataCenterId);
		}
		return result;
	}

	@Override
	public String toString() {

		return this.dataCenterId + " " + this.region + " " + this.latencyMillis + " " + this.serviceName;
	}

}

public class DataCenterLatencyRecord {

	public static void main(String[] args) {
		LatencyRecord l1 = new LatencyRecord("DC101", "Asia-Pacific", 45, "PaymentService");
		LatencyRecord l2 = new LatencyRecord("DC102", "Europe", 120, "AuthenticationService");
		LatencyRecord l3 = new LatencyRecord("DC103", "North-America", 30, "OrderService");
		LatencyRecord l4 = new LatencyRecord("DC104", "Asia-Pacific", 85, "NotificationService");
		LatencyRecord l5 = new LatencyRecord("DC105", "Europe", 60, "InventoryService");
		LatencyRecord l6 = new LatencyRecord("DC106", "South-America", 150, "ShippingService");
		LatencyRecord l7 = new LatencyRecord("DC107", "Asia-Pacific", 20, "UserService");
		LatencyRecord l8 = new LatencyRecord("DC108", "North-America", 95, "FraudDetectionService");
		
		TreeSet<LatencyRecord> latencyRecords = new TreeSet<LatencyRecord>();
		latencyRecords.add(l1);
		latencyRecords.add(l2);
		latencyRecords.add(l3);
		latencyRecords.add(l4);
		latencyRecords.add(l5);
		latencyRecords.add(l6);
		latencyRecords.add(l7);
		latencyRecords.add(l8);
		
		System.out.println(latencyRecords.size());
		
		for(LatencyRecord l : latencyRecords) {
			System.out.println(l);
		}
		
		System.out.println();
		System.out.println(latencyRecords.ceiling(l8));
		System.out.println(latencyRecords.floor(l7));
		System.out.println(latencyRecords.higher(l6));
		System.out.println(latencyRecords.lower(l8));
		System.out.println(latencyRecords.pollLast());
		
	}

}
