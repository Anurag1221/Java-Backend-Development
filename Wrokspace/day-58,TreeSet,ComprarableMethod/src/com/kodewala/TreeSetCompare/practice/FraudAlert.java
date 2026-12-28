package com.kodewala.TreeSetCompare.practice;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.TreeSet;

enum RiskLevel {
	LOW, MEDIUM, HIGH, CRITICAL
}

class Alert implements Comparable<Alert> {

	private final String alertId;
	private final RiskLevel riskLevel;
	private final LocalDateTime raisedAt;

	public Alert(String alertId, RiskLevel riskLevel, LocalDateTime raisedAt) {
		this.alertId = alertId;
		this.riskLevel = riskLevel;
		this.raisedAt = raisedAt;
	}

	@Override
	public int compareTo(Alert a) {

		int result = a.riskLevel.compareTo(this.riskLevel);

		if (result == 0) {
			return this.raisedAt.compareTo(a.raisedAt);
		}

		if (result == 0) {
			return this.alertId.compareTo(a.alertId);
		}

		return result;

	}

	@Override
	public String toString() {
		return this.alertId + " " + this.riskLevel + " " + this.raisedAt.toLocalTime();
	}

	public char[] pollFirst() {
		// TODO Auto-generated method stub
		return null;
	}

}

public class FraudAlert {

	public static void main(String[] args) {
		TreeSet<Alert> alerts = new TreeSet<Alert>();

		alerts.add(new Alert("A1", RiskLevel.HIGH, LocalDateTime.of(2026, 12, 22, 10, 15)));
		alerts.add(new Alert("A2", RiskLevel.CRITICAL, LocalDateTime.of(2026, 12, 22, 10, 30)));
		alerts.add(new Alert("A3", RiskLevel.HIGH, LocalDateTime.of(2026, 12, 22, 9, 50)));
		alerts.add(new Alert("A4", RiskLevel.LOW, LocalDateTime.of(2026, 12, 22, 8, 0)));
		alerts.add(new Alert("A5", RiskLevel.CRITICAL, LocalDateTime.of(2026, 12, 22, 10, 5)));

		while (!alerts.isEmpty()) {
			System.out.println("Processing " + alerts.pollFirst());
		}
	}

}
