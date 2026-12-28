package com.kodewala.map.practice;

import java.util.HashMap;
import java.util.Map.Entry;

class PaymentRequest {
	String transactionReference;
	String merchantId;
	double amount;
	String paymentStatus;

	public PaymentRequest(String transactionReference, String merchantId, double amount, String paymentStatus) {
		super();
		this.transactionReference = transactionReference;
		this.merchantId = merchantId;
		this.amount = amount;
		this.paymentStatus = paymentStatus;
	}

	@Override
	public boolean equals(Object obj) {

		PaymentRequest pay = (PaymentRequest) obj;
		return this.transactionReference.equals(pay.transactionReference);
	}

	@Override
	public int hashCode() {

		return this.transactionReference.hashCode();
	}

	@Override
	public String toString() {
		return this.transactionReference + " " + this.merchantId + " " + this.amount + " " + this.paymentStatus;
	}

}

public class PaymentRequestRegistry {

	public static void main(String[] args) {

		PaymentRequest p1 = new PaymentRequest("TXN001", "M001", 100.0, "SUCCESS");
		PaymentRequest p2 = new PaymentRequest("TXN002", "M002", 250.0, "PENDING");
		PaymentRequest p3 = new PaymentRequest("TXN003", "M003", 150.0, "FAILED");
		PaymentRequest p4 = new PaymentRequest("TXN004", "M004", 300.0, "SUCCESS");
		PaymentRequest p5 = new PaymentRequest("TXN005", "M005", 200.0, "PENDING");
		PaymentRequest p6 = new PaymentRequest("TXN006", "M006", 500.0, "SUCCESS");

		HashMap<String, PaymentRequest> paymentMap = new HashMap<String, PaymentRequest>();
		paymentMap.put("TXN001", p1);
		paymentMap.put("TXN002", p2);
		paymentMap.put("TXN003", p3);
		paymentMap.put("TXN004", p4);
		paymentMap.put("TXN005", p5);
		paymentMap.put("TXN006", p6);

		PaymentRequest p7 = new PaymentRequest("TXN004", "M004", 300.0, "SUCCESS");
		paymentMap.put("TXN004", p7);

		for (Entry<String, PaymentRequest> entry : paymentMap.entrySet()) {
			System.out.println(entry.getKey() + " " + entry.getValue());
		}

		System.out.println();
		PaymentRequest request = paymentMap.get("TXN001");
		if (request != null) {
			System.out.println(request.paymentStatus);
		} else {
			System.out.println("Payment request not found");
		}

	}

}
