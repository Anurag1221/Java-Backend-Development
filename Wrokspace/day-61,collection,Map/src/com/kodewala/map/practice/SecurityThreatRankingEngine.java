package com.kodewala.map.practice;

import java.util.Map.Entry;
import java.util.TreeMap;

class SecurityThreat implements Comparable<SecurityThreat> {
	String threatId;
	String threatType;
	int severityScore;
	String affectedServer;

	public SecurityThreat(String threatId, String threatType, int severityScore, String affectedServer) {
		super();
		this.threatId = threatId;
		this.threatType = threatType;
		this.severityScore = severityScore;
		this.affectedServer = affectedServer;
	}

	@Override
	public int compareTo(SecurityThreat s) {

		int result = Integer.compare(this.severityScore, s.severityScore);

		if (result == 0) {
			return this.threatId.compareTo(s.threatId);
		}

		return result;
	}

	@Override
	public String toString() {
		return this.threatId + " " + this.threatType + " " + this.severityScore + " " + this.affectedServer;
	}

}

public class SecurityThreatRankingEngine {

	public static void main(String[] args) {
		TreeMap<SecurityThreat, String> threats = new TreeMap<>();

		threats.put(new SecurityThreat("TH001", "Suspicious login", 3, "Server-A"), "Under review");
		threats.put(new SecurityThreat("TH002", "Malware alert", 5, "Server-B"), "Investigating");
		threats.put(new SecurityThreat("TH003", "Unusual traffic", 2, "Server-C"), "Monitoring");
		threats.put(new SecurityThreat("TH004", "Unauthorized access", 4, "Server-D"), "Investigating");
		threats.put(new SecurityThreat("TH005", "Failed logins", 1, "Server-E"), "Monitoring");
		threats.put(new SecurityThreat("TH006", "Data exposure alert", 5, "Server-F"), "Under review");
		threats.put(new SecurityThreat("TH007", "Firewall warning", 3, "Server-G"), "Resolved");

		for (Entry<SecurityThreat, String> entry : threats.entrySet()) {

			System.out.println(entry.getKey() + " " + entry.getValue());
		}
	}

}
