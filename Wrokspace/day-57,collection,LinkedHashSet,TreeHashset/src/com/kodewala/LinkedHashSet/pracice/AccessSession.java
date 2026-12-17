package com.kodewala.LinkedHashSet.pracice;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

class Session {

	String sessionId;
	String userId;
	String deviceType;

	public Session(String sessionId, String userId, String deviceType) {
		super();
		this.sessionId = sessionId;
		this.userId = userId;
		this.deviceType = deviceType;
	}
	
	@Override
	public boolean equals(Object obj) {
		 
		Session ses = (Session) obj;
		return ses.sessionId.equals(this.sessionId);
	}
	
	@Override
	public int hashCode() {
		
		return this.sessionId.hashCode();
	}
	
	@Override
	public String toString() {
		return sessionId + " | " + userId + " | " + deviceType;
	}

}

public class AccessSession {

	public static void main(String[] args) {
		
		Session s1 = new Session("SID101", "USER01", "Laptop");
        Session s2 = new Session("SID102", "USER02", "Mobile");
        Session s3 = new Session("SID103", "USER03", "Tablet");
        Session s4 = new Session("SID104", "USER04", "Desktop");
        Session s5 = new Session("SID105", "USER05", "Mobile");
        Session s6 = new Session("SID106", "USER06", "Laptop");
        Session s7 = new Session("SID107", "USER07", "Tablet");
        
        Set<Session> sessions = new LinkedHashSet<Session>();
        sessions.add(s1);
        sessions.add(s2);
        sessions.add(s3);
        sessions.add(s4);
        sessions.add(s5);
        sessions.add(s6);
        sessions.add(s7);
        
        for(Session s : sessions) {
        		
        		System.out.println(s);
        }
	}

}
