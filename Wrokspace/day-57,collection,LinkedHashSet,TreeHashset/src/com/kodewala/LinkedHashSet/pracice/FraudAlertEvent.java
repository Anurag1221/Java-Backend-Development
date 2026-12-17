package com.kodewala.LinkedHashSet.pracice;

import java.util.LinkedHashSet;

class Event {

	String eventId;
	String transactionId;
	String detectionSource;
	String riskLevel;

	public Event(String eventId, String transactionId, String detectionSource, String riskLevel) {
		super();
		this.eventId = eventId;
		this.transactionId = transactionId;
		this.detectionSource = detectionSource;
		this.riskLevel = riskLevel;
	}

	@Override
	public boolean equals(Object obj) {
		Event event = (Event) obj;
		return event.eventId.equals(this.eventId);
	}

	@Override
	public int hashCode() {

		return this.eventId.hashCode();
	}
	
	@Override
	public String toString() {

		return this.eventId +" | "+ this.transactionId +" | "+ this.detectionSource +" | "+ this.riskLevel;
	}

}

public class FraudAlertEvent {

	public static void main(String[] args) {

		Event e1 = new Event("EVT101", "TXN501", "PaymentMonitor", "High");
		Event e2 = new Event("EVT102", "TXN502", "RiskEngine", "Medium");
		Event e3 = new Event("EVT103", "TXN503", "FraudScanner", "Critical");
		Event e4 = new Event("EVT104", "TXN504", "SecurityMonitor", "Low");
		Event e5 = new Event("EVT105", "TXN505", "PaymentMonitor", "High");
		Event e6 = new Event("EVT106", "TXN506", "RiskEngine", "Medium");
		Event e7 = new Event("EVT107", "TXN507", "FraudScanner", "Critical");
		Event e8 = new Event("EVT108", "TXN508", "SecurityMonitor", "High");
		Event e9 = new Event("EVT101", "TXN501", "RiskEngine", "Critical");
		Event e10 = new Event("EVT103", "TXN503", "PaymentMonitor", "High");


		LinkedHashSet<Event> events = new LinkedHashSet<Event>();
		events.add(e1);
		events.add(e2);
		events.add(e3);
		events.add(e4);
		events.add(e5);
		events.add(e6);
		events.add(e7);
		events.add(e8);
		events.add(e9);
		events.add(e10);
		
		System.out.println(events.size());
		
		for(Event e: events) {
			System.out.println(e);
		}

	}

}
