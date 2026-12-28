package com.kodewala.TreeHashSet.practice;

import java.util.TreeSet;

class RiskAssessment implements Comparable<RiskAssessment>{

	String transactionId;
	String merchantId;
	int riskScore;
	double transactionAmount;

	public RiskAssessment(String transactionId, String merchantId, int riskScore, double transactionAmount) {
		super();
		this.transactionId = transactionId;
		this.merchantId = merchantId;
		this.riskScore = riskScore;
		this.transactionAmount = transactionAmount;
	}
	
	@Override
	public int compareTo(RiskAssessment r) {
		
		int result = Integer.compare(r.riskScore, this.riskScore);
		
		if(result == 0) {
			return r.transactionId.compareTo(this.transactionId);
		}
		return result;
	}
	
	@Override
	public String toString() {
		
		return this.transactionId +" "+ this.merchantId +" "+ this.riskScore +" "+ this.transactionAmount;
	}

}

public class PaymentRiskAssessment {

	public static void main(String[] args) {
		
		RiskAssessment a1 = new RiskAssessment("TXN101", "MER001", 85, 25000.50);
		RiskAssessment a2 = new RiskAssessment("TXN102", "MER002", 45, 15000.00);
		RiskAssessment a3 = new RiskAssessment("TXN103", "MER003", 90, 50000.00);
		RiskAssessment a4 = new RiskAssessment("TXN104", "MER004", 20, 5000.00);
		RiskAssessment a5 = new RiskAssessment("TXN105", "MER005", 65, 12000.00);
		RiskAssessment a6 = new RiskAssessment("TXN106", "MER006", 30, 8000.00);
		RiskAssessment a7 = new RiskAssessment("TXN107", "MER007", 75, 35000.00);
		RiskAssessment a8 = new RiskAssessment("TXN108", "MER008", 10, 2000.00);
		//duplicate riskid
		RiskAssessment a9 = new RiskAssessment("TXN109", "MER008", 10, 2000.00);
		
		TreeSet<RiskAssessment> assess = new TreeSet<RiskAssessment>();
		assess.add(a1);
		assess.add(a2);
		assess.add(a3);
		assess.add(a4);
		assess.add(a5);
		assess.add(a6);
		assess.add(a7);
		assess.add(a8);
		assess.add(a9);
		
		for(RiskAssessment a : assess) {
			System.out.println(a);
		}
		
		System.out.println(assess.size());
		
		System.out.println(assess.higher(a1));
		System.out.println(assess.lower(a9));
		
		System.out.println(assess.contains(a5));
	}

}
