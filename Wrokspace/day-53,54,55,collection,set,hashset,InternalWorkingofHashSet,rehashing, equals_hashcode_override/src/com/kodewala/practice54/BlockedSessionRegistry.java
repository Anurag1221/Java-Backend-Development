package com.kodewala.practice54;

import java.util.HashSet;

public class BlockedSessionRegistry {

	public static void main(String[] args) {
		// Create a HashSet of session IDs
		HashSet<String> sessionIds = new HashSet<>();

		// Add 7 session IDs
		sessionIds.add("SES101");
		sessionIds.add("SES102");
		sessionIds.add("SES103");
		sessionIds.add("SES104");
		sessionIds.add("SES105");
		sessionIds.add("SES106");
		sessionIds.add("SES107");
		
		System.out.println(sessionIds.contains("SES104"));
		System.out.println(sessionIds.contains("SES110"));

	}

}
