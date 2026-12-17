package com.kodewala.practice55;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class SessionProcess {

	String sessionID;
	String userID;
	String deviceID;

	public SessionProcess(String sessionID, String userID, String deviceID) {
		super();
		this.sessionID = sessionID;
		this.userID = userID;
		this.deviceID = deviceID;
	}
	
	@Override
	public boolean equals(Object obj) {
		
		SessionProcess process = (SessionProcess) obj;
		return process.sessionID.equals(this.sessionID);
	}
	
	public int hashCode() {
		
		return Objects.hash(this.sessionID, this.userID, this.deviceID);
	}

}

public class AccessSessionRegistry {

	public static void main(String[] args) {

		SessionProcess s1 = new SessionProcess("SES101", "USER01", "Laptop");
		SessionProcess s2 = new SessionProcess("SES102", "USER02", "Mobile");
		SessionProcess s3 = new SessionProcess("SES103", "USER03", "Desktop");
		SessionProcess s4 = new SessionProcess("SES104", "USER04", "Mac");
		SessionProcess s5 = new SessionProcess("SES102", "USER02", "Mobile");
		SessionProcess s6 = new SessionProcess("SES105", "USER05", "Linux");
		SessionProcess s7 = new SessionProcess("SES101", "USER01", "Laptop");
		
		Set<SessionProcess> set = new HashSet<SessionProcess>();
		set.add(s1);
		set.add(s2);
		set.add(s3);
		set.add(s4);
		set.add(s5);
		set.add(s6);
		set.add(s7);
		
		System.out.println(s1.equals(s2));
		
		System.out.println(set.size());
	}

}
