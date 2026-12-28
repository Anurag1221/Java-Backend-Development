package com.kodewala.iterator.practice;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;

class FraudAlert {

	String transactionId;
	String customerRegion;
	int riskScore;
	String alertStatus;

	public FraudAlert(String transactionId, String customerRegion, int riskScore, String alertStatus) {
		super();
		this.transactionId = transactionId;
		this.customerRegion = customerRegion;
		this.riskScore = riskScore;
		this.alertStatus = alertStatus;
	}

	@Override
	public String toString() {

		return this.transactionId + " " + this.customerRegion + " " + this.riskScore + " " + this.alertStatus;
	}

}

public class FraudAlertInvestigation {

	public static void main(String[] args) {
		HashMap<String, FraudAlert> alerts = new HashMap<>();

		// Insert 10 fraud alert records
		alerts.put("TXN101", new FraudAlert("TXN101", "Mumbai", 90, "HIGH"));
		alerts.put("TXN102", new FraudAlert("TXN102", "Delhi", 45, "MEDIUM"));
		alerts.put("TXN103", new FraudAlert("TXN103", "Pune", 25, "LOW"));
		alerts.put("TXN104", new FraudAlert("TXN104", "Chennai", 85, "HIGH"));
		alerts.put("TXN105", new FraudAlert("TXN105", "Hyderabad", 60, "MEDIUM"));
		alerts.put("TXN106", new FraudAlert("TXN106", "Bengaluru", 95, "HIGH"));
		alerts.put("TXN107", new FraudAlert("TXN107", "Kolkata", 30, "LOW"));
		alerts.put("TXN108", new FraudAlert("TXN108", "Ahmedabad", 55, "MEDIUM"));
		alerts.put("TXN109", new FraudAlert("TXN109", "Jaipur", 80, "HIGH"));
		alerts.put("TXN110", new FraudAlert("TXN110", "Surat", 20, "LOW"));

		Set<Entry<String, FraudAlert>> set = alerts.entrySet();
		Iterator<Entry<String, FraudAlert>> itr = set.iterator();
		int count = 0;
		// greater than 75 risk score
		System.out.println("----------greater than 75 risk score----------");
		while (itr.hasNext()) {
			Entry<String, FraudAlert> entry = itr.next();

			if (entry.getValue().riskScore > 75) {

				System.out.println(entry.getKey() + " " + entry.getValue());
			}

			if ("HIGH".equals(entry.getValue().alertStatus)) {

				count++;
			}
		}
		System.out.println("Count of HIGH: " + count);

		// Remove transactions LOW
		System.out.println("-----------Remove transactions CLOSED-----------");
		Iterator<Entry<String, FraudAlert>> itr1 = set.iterator();
		while (itr1.hasNext()) {
			Entry<String, FraudAlert> entry = itr1.next();

			if ("LOW".equals(entry.getValue().alertStatus)) {

				itr1.remove();
			}
		}
		System.out.println(alerts);

	}

}
