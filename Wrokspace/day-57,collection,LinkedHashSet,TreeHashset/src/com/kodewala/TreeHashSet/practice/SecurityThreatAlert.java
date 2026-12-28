package com.kodewala.TreeHashSet.practice;

import java.util.TreeSet;

class ThreatAlert implements Comparable<ThreatAlert> {
	String alertId;
	String threatName;
	int severityLevel;

	public ThreatAlert(String alertId, String threatName, int severityLevel) {
		super();
		this.alertId = alertId;
		this.threatName = threatName;
		this.severityLevel = severityLevel;
	}

	@Override
	public int compareTo(ThreatAlert t) {

		return Integer.compare(t.severityLevel, this.severityLevel);
	}
	
	@Override
	public String toString() {
		
		return this.alertId +" "+ this.threatName +" "+ this.severityLevel;
	}

}

public class SecurityThreatAlert {

	public static void main(String[] args) {
		ThreatAlert a1 = new ThreatAlert("ALERT101", "SQL Injection", 5);
		ThreatAlert a2 = new ThreatAlert("ALERT102", "DDoS Attack", 4);
		ThreatAlert a3 = new ThreatAlert("ALERT103", "Malware", 3);
		ThreatAlert a4 = new ThreatAlert("ALERT104", "Phishing", 2);
		ThreatAlert a5 = new ThreatAlert("ALERT105", "Ransomware", 5);
		ThreatAlert a6 = new ThreatAlert("ALERT106", "Brute Force", 1);
		
		TreeSet<ThreatAlert> alerts = new TreeSet<ThreatAlert>();
		alerts.add(a1);
		alerts.add(a2);
		alerts.add(a3);
		alerts.add(a4);
		alerts.add(a5);
		alerts.add(a6);
		
		for(ThreatAlert a : alerts) {
			System.out.println(a);
		}
		
		System.out.println();
		System.out.println(alerts.first());
		System.out.println(alerts.last());
		System.out.println(alerts.size());
		
	}

}
