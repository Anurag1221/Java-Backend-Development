package com.kodewala.LinkedHashSet.pracice;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;

class AuditRecord {

	String requestId;
	String endpoint;
	String httpMethod;
	int responseCode;

	public AuditRecord(String requestId, String endpoint, String httpMethod, int responseCode) {
		super();
		this.requestId = requestId;
		this.endpoint = endpoint;
		this.httpMethod = httpMethod;
		this.responseCode = responseCode;
	}

	@Override
	public boolean equals(Object obj) {

		AuditRecord auditRecord = (AuditRecord) obj;
		return auditRecord.requestId.equals(this.requestId);
	}

	@Override
	public int hashCode() {
		return this.requestId.hashCode();
	}

	@Override
	public String toString() {
		return this.requestId + " | " + this.endpoint + " | " + httpMethod + " | " + responseCode;
	}
}

public class RequestAuditRecord {

	public static void main(String[] args) {
		AuditRecord r1 = new AuditRecord("REQ101", "/login", "POST", 200);
		AuditRecord r2 = new AuditRecord("REQ102", "/users", "GET", 200);
		AuditRecord r3 = new AuditRecord("REQ103", "/payments", "POST", 201);
		AuditRecord r4 = new AuditRecord("REQ104", "/orders", "GET", 200);
		AuditRecord r5 = new AuditRecord("REQ105", "/profile", "PUT", 200);
		AuditRecord r6 = new AuditRecord("REQ106", "/logout", "POST", 200);
		AuditRecord r7 = new AuditRecord("REQ107", "/products", "GET", 200);
		AuditRecord r8 = new AuditRecord("REQ108", "/refund", "POST", 400);
		AuditRecord r9 = new AuditRecord("REQ109", "/notifications", "GET", 200);
		AuditRecord r10 = new AuditRecord("REQ110", "/settings", "PUT", 200);
		AuditRecord r11 = new AuditRecord("REQ101", "/admin", "DELETE", 403);
		AuditRecord r12 = new AuditRecord("REQ103", "/transactions", "GET", 200);
		AuditRecord r13 = new AuditRecord("REQ105", "/account", "PATCH", 204);

		LinkedHashSet<AuditRecord> audit = new LinkedHashSet<AuditRecord>();
		audit.add(r1);
		audit.add(r2);
		audit.add(r3);
		audit.add(r4);
		audit.add(r5);
		audit.add(r6);
		audit.add(r7);
		audit.add(r8);
		audit.add(r9);
		audit.add(r10);
		audit.add(r11);
		audit.add(r12);
		audit.add(r13);

		System.out.println(audit.size());

		for (AuditRecord r : audit) {
			System.out.println(r);

		}

	}

}
