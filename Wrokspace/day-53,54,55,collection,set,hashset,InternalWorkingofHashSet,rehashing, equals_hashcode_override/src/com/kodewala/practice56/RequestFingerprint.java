package com.kodewala.practice56;

import java.util.HashSet;
import java.util.Iterator;

class Fingerprint {

	String clientId;
	String idempotencyKey;
	String endpoint;

	public Fingerprint(String clientId, String idempotencyKey, String endpoint) {
		super();
		this.clientId = clientId;
		this.idempotencyKey = idempotencyKey;
		this.endpoint = endpoint;
	}

	@Override
	public boolean equals(Object obj) {

		Fingerprint finger = (Fingerprint) obj;
		return finger.clientId.equals(this.clientId) && finger.idempotencyKey.equals(this.idempotencyKey) && finger.endpoint.equals(this.endpoint);
	}

	@Override
	public int hashCode() {

		return this.clientId.hashCode() + this.idempotencyKey.hashCode() + this.endpoint.hashCode();
	}
	
	@Override
	public String toString() {
	    return clientId + " | " + idempotencyKey + " | " + endpoint;
	}
}

public class RequestFingerprint {

	public static void main(String[] args) {

		Fingerprint f1 = new Fingerprint("FP101", "DEV01", "USER01");
		Fingerprint f2 = new Fingerprint("FP102", "DEV02", "USER02");
		Fingerprint f3 = new Fingerprint("FP103", "DEV03", "USER03");
		Fingerprint f4 = new Fingerprint("FP104", "DEV04", "USER04");
		Fingerprint f5 = new Fingerprint("FP105", "DEV05", "USER05");
		Fingerprint f6 = new Fingerprint("FP106", "DEV06", "USER06");
		Fingerprint f7 = new Fingerprint("FP107", "DEV07", "USER07");
		Fingerprint f8 = new Fingerprint("FP108", "DEV08", "USER08");
		Fingerprint f9 = new Fingerprint("FP101", "DEV01", "USER01");
		Fingerprint f10 = new Fingerprint("FP103", "DEV03", "USER03");
		Fingerprint f11 = new Fingerprint("FP105", "DEV05", "USER05");

		HashSet<Fingerprint> set = new HashSet<Fingerprint>();
		set.add(f1);
		set.add(f2);
		set.add(f3);
		set.add(f4);
		set.add(f5);
		set.add(f6);
		set.add(f7);
		set.add(f8);
		set.add(f9);
		set.add(f10);
		set.add(f11);

		System.out.println(set.size());
		
		for (Fingerprint fingerprint : set) {
			System.out.println(fingerprint);
		}

	}

}
