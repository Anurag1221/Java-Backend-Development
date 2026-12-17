package com.kodewala.LinkedHashSet.pracice;

import java.util.Iterator;
import java.util.LinkedHashSet;

class ProcessingEvent {

	String eventId;
	String paymentId;
	String sourceService;
	String eventType;
	double amount;

	public ProcessingEvent(String eventId, String paymentId, String sourceService, String eventType, double amount) {
		super();
		this.eventId = eventId;
		this.paymentId = paymentId;
		this.sourceService = sourceService;
		this.eventType = eventType;
		this.amount = amount;
	}

	@Override
	public boolean equals(Object obj) {

		ProcessingEvent event = (ProcessingEvent) obj;
		return event.eventId.equals(this.eventId);
	}

	@Override
	public int hashCode() {

		return this.eventId.hashCode();
	}

	@Override
	public String toString() {

		return eventId + " | " + paymentId + " | " + sourceService + " | " + eventType + " | " + amount;
	}

}

public class PaymentProcessingEvent {

	public static void main(String[] args) {
		ProcessingEvent pv1 = new ProcessingEvent("EVT101", "TXN501", "PaymentService", "PAYMENT_INITIATED", 0);
		ProcessingEvent pv2 = new ProcessingEvent("EVT102", "TXN502", "OrderService", "ORDER_CREATED", 0);
		ProcessingEvent pv3 = new ProcessingEvent("EVT103", "TXN503", "PaymentService", "PAYMENT_SUCCESS", 0);
		ProcessingEvent pv4 = new ProcessingEvent("EVT104", "TXN504", "WalletService", "WALLET_DEBITED", 0);
		ProcessingEvent pv5 = new ProcessingEvent("EVT105", "TXN505", "NotificationService", "SMS_SENT", 0);
		ProcessingEvent pv6 = new ProcessingEvent("EVT106", "TXN506", "PaymentService", "PAYMENT_FAILED", 1);
		ProcessingEvent pv7 = new ProcessingEvent("EVT107", "TXN507", "RefundService", "REFUND_INITIATED", 0);
		ProcessingEvent pv8 = new ProcessingEvent("EVT108", "TXN508", "OrderService", "ORDER_CANCELLED", 0);
		ProcessingEvent pv9 = new ProcessingEvent("EVT109", "TXN509", "WalletService", "WALLET_CREDITED", 0);
		ProcessingEvent pv10 = new ProcessingEvent("EVT110", "TXN510", "PaymentService", "PAYMENT_SUCCESS", 0);
		ProcessingEvent pv11 = new ProcessingEvent("EVT111", "TXN511", "RefundService", "REFUND_COMPLETED", 0);
		ProcessingEvent pv12 = new ProcessingEvent("EVT112", "TXN512", "NotificationService", "EMAIL_SENT", 0);

		// 4. Add duplicate event IDs from different microservices
		ProcessingEvent pv13 = new ProcessingEvent("EVT101", "TXN501", "OrderService", "PAYMENT_INITIATED", 2);
		ProcessingEvent pv14 = new ProcessingEvent("EVT103", "TXN503", "NotificationService", "PAYMENT_SUCCESS", 1);
		ProcessingEvent pv15 = new ProcessingEvent("EVT106", "TXN506", "RiskService", "PAYMENT_FAILED", 2);

		LinkedHashSet<ProcessingEvent> events = new LinkedHashSet<ProcessingEvent>();
		events.add(pv1);
		events.add(pv2);
		events.add(pv3);
		events.add(pv4);
		events.add(pv5);
		events.add(pv6);
		events.add(pv7);
		events.add(pv8);
		events.add(pv9);
		events.add(pv10);
		events.add(pv11);
		events.add(pv12);
		events.add(pv13);
		events.add(pv14);

		System.out.println(events.size());

		for (ProcessingEvent pv : events) {

			System.out.println(pv);
		}

		events.remove(pv6);

		for (ProcessingEvent pv : events) {

			System.out.println(pv);
		}

		// Failed payment
		ProcessingEvent fp1 = new ProcessingEvent("EVT103", "PAY503", "RetryService", "PAYMENT_FAILED", 3200);
		ProcessingEvent fp2 = new ProcessingEvent("EVT106", "PAY506", "ReconciliationService", "PAYMENT_FAILED", 1200);
		ProcessingEvent fp3 = new ProcessingEvent("EVT109", "PAY509", "RetryService", "PAYMENT_FAILED", 600);
		ProcessingEvent fp4 = new ProcessingEvent("EVT113", "PAY513", "PaymentService", "PAYMENT_FAILED", 700);

		LinkedHashSet<ProcessingEvent> failedPaymentEvents = new LinkedHashSet<ProcessingEvent>();
		failedPaymentEvents.add(fp1);
		failedPaymentEvents.add(fp2);
		failedPaymentEvents.add(fp3);
		failedPaymentEvents.add(fp4);

		// 8. Perform addAll()
		// Merge failed events into the main collection
		System.out.println("\nAddAll Result: " + events.addAll(failedPaymentEvents));

		// 9. Perform containsAll()
		System.out.println("ContainsAll Result: " + events.containsAll(failedPaymentEvents));

		// 10. Perform removeAll()
		// Remove failed events from the active event collection
		System.out.println("RemoveAll Result: " + events.removeAll(failedPaymentEvents));

		// 11. Print failed events
		System.out.println("\nFailed Payment Events:");

		for (ProcessingEvent event : failedPaymentEvents) {
			System.out.println(event);
		}

		System.out.println("\nTotal Active Events: " + failedPaymentEvents.size());
	}

}
