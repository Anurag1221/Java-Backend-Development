package com.kodewala.practice56;

import java.util.HashSet;

class Fraud {

	String eventId;
	String transactionId;
	String detectionSource;
	String riskLevel;

	public Fraud(String eventId, String transactionId, String detectionSource, String riskLevel) {
		super();
		this.eventId = eventId;
		this.transactionId = transactionId;
		this.detectionSource = detectionSource;
		this.riskLevel = riskLevel;
	}

	@Override
	public boolean equals(Object obj) {

		Fraud fraud = (Fraud) obj;
		return fraud.eventId.equals(this.eventId) && fraud.transactionId.equals(this.transactionId)
				&& fraud.detectionSource.equals(this.detectionSource) && fraud.riskLevel.equals(this.riskLevel);
	}

	@Override
	public int hashCode() {

		return this.eventId.hashCode() + this.transactionId.hashCode() + this.detectionSource.hashCode()
				+ this.riskLevel.hashCode();
	}

	// Display object details
	@Override
	public String toString() {
		return eventId + " | " + transactionId + " | " + detectionSource + " | " + riskLevel;
	}
}

public class FraudDetectionEvent {

	public static void main(String[] args) {

		Fraud f1 = new Fraud("EV101", "TX501", "AI Engine", "HIGH");
		Fraud f2 = new Fraud("EV102", "TX502", "Rule Engine", "MEDIUM");
		Fraud f3 = new Fraud("EV103", "TX503", "ML Model", "HIGH");
		Fraud f4 = new Fraud("EV104", "TX504", "Manual Review", "LOW");
		Fraud f5 = new Fraud("EV105", "TX505", "AI Engine", "CRITICAL");
		Fraud f6 = new Fraud("EV106", "TX506", "Rule Engine", "MEDIUM");
		Fraud f9 = new Fraud("EV107", "TX501", "AI Engine", "HIGH");
		Fraud f10 = new Fraud("EV108", "TX502", "ML Model", "CRITICAL");

		HashSet<Fraud> set = new HashSet<Fraud>();
		set.add(f1);
		set.add(f2);
		set.add(f3);
		set.add(f4);
		set.add(f5);
		set.add(f6);
		set.add(f9);
		set.add(f10);

		System.out.println(set.size());

		System.out.println(set);

		for (Fraud event : set) {
			System.out.println(event);
			System.out.println();
		}

	}

}
