package com.kodewala.practice56;

import java.util.HashSet;
import java.util.Set;

class Login {
	String sessionId;
	String userId;
	String deviceType;

	public Login(String sessionId, String userId, String deviceType) {
		super();
		this.sessionId = sessionId;
		this.userId = userId;
		this.deviceType = deviceType;
	}
	
//	@Override
//	public boolean equals(Object obj) {
//
//		Login login = (Login) obj;
//		return login.sessionId.equals(this.sessionId);
//	}

	@Override
	public int hashCode() {

		return this.sessionId.hashCode();
	}

}

public class LoginSession {

	public static void main(String[] args) {

		Login s1 = new Login("SES101", "Anurag", "ACTIVE");
		Login s2 = new Login("SES101", "Anurag", "EXPIRED");
		Login s3 = new Login("SES102", "Rahul", "ACTIVE");
		Login s4 = new Login("SES103", "Amit", "ACTIVE");
		Login s5 = new Login("SES104", "Priya", "EXPIRED");
		Login s6 = new Login("SES105", "Neha", "ACTIVE");
		Login s7 = new Login("SES102", "Rahul", "EXPIRED");
		
		Set<Login> set = new HashSet<Login>();
		set.add(s1);
		set.add(s2);
		set.add(s3);
		set.add(s4);
		set.add(s5);
		set.add(s6);
		set.add(s7);
		
		System.out.println(s1.equals(s2));
		System.out.println(s1.hashCode() + " " + s2.hashCode());
		System.out.println(set.size());
	}

}
