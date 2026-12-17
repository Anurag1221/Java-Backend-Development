package com.kodewala.practice56;

import java.util.HashSet;

class Event {

	String transactionId;
	String sourceService;
	String eventType;
	long timestamp;
	double amount;

	public Event(String transactionId, String sourceService, String eventType, long timestamp, double amount) {
		super();
		this.transactionId = transactionId;
		this.sourceService = sourceService;
		this.eventType = eventType;
		this.timestamp = timestamp;
		this.amount = amount;
	}

	@Override
	public boolean equals(Object obj) {

		Event event = (Event) obj;
		return event.transactionId.equals(this.transactionId) && event.eventType.equals(this.eventType);
	}

	@Override
	public int hashCode() {

		return this.transactionId.hashCode() + this.eventType.hashCode();
	}

	@Override
	public String toString() {
		return transactionId + " | " + sourceService + " | " + eventType + " | " + timestamp + " | " + amount;
	}

}

public class TransactionEvent {

	public static void main(String[] args) {

		Event e1 = new Event("EV101", "TX101", "PAYMENT", 1000, 1);
		Event e2 = new Event("EV102", "TX101", "REFUND", 2000, 2);
		Event e3 = new Event("EV103", "TX102", "PAYMENT", 3000, 1);
		Event e4 = new Event("EV104", "TX103", "LOGIN", 4000, 3);
		Event e5 = new Event("EV105", "TX101", "PAYMENT", 5000, 2);
		Event e6 = new Event("EV106", "TX104", "PAYMENT", 6000, 1);

		HashSet<Event> events = new HashSet<Event>();
		events.add(e1);
		events.add(e2);
		events.add(e3);
		events.add(e4);
		events.add(e5);
		events.add(e6);

		System.out.println(events.size());

		for (Event event : events) {
			System.out.println(event);
		}
	}

}
