package com.kodewala.LinkedHashSet.pracice;

import java.util.LinkedHashSet;

class Record {

	String trackingNumber;
	String courierName;
	String deliveryStatus;

	public Record(String trackingNumber, String courierName, String deliveryStatus) {
		super();
		this.trackingNumber = trackingNumber;
		this.courierName = courierName;
		this.deliveryStatus = deliveryStatus;
	}
	
	@Override
	public boolean equals(Object obj) {
		
		Record re =(Record) obj;
		return re.trackingNumber.equals(this.trackingNumber);
	}
	
	@Override
	public int hashCode() {
		
		return this.trackingNumber.hashCode();
	}
	
	public String toString() {
		
		return trackingNumber + " | " + courierName + " | " + deliveryStatus;
	}

}

public class ShipmentRecord {

	public static void main(String[] args) {
		Record r1 = new Record("TRK101", "BlueDart", "Shipped");
		Record r2 = new Record("TRK102", "Delhivery", "In Transit");
		Record r3 = new Record("TRK103", "DTDC", "Delivered");
		Record r4 = new Record("TRK104", "Amazon", "Processing");
		Record r5 = new Record("TRK105", "Ecom Express", "Shipped");
		Record r6 = new Record("TRK106", "BlueDart", "In Transit");
		Record r7 = new Record("TRK101", "Delhivery", "Delivered");
		Record r8 = new Record("TRK103", "BlueDart", "Shipped");
		
		LinkedHashSet<Record> rec = new LinkedHashSet<Record>(); 
		rec.add(r1);
		rec.add(r2);
		rec.add(r3);
		rec.add(r4);
		rec.add(r5);
		rec.add(r6);
		rec.add(r7);
		rec.add(r8);
		
		System.out.println(rec.size());
		
		for(Record r : rec) {
			System.out.println(r);
		}
	
	}

}
