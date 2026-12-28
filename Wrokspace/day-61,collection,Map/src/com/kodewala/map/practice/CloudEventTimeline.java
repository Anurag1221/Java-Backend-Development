package com.kodewala.map.practice;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;

public class CloudEventTimeline {

	public static void main(String[] args) {
		LinkedHashMap<String, String> serverEvents = new LinkedHashMap<String, String>();
		serverEvents.put("EVT001", "Server started");
		serverEvents.put("EVT002", "User logged in");
		serverEvents.put("EVT003", "Database connected");
		serverEvents.put("EVT004", "File uploaded");
		serverEvents.put("EVT005", "Request received");
		serverEvents.put("EVT006", "Connection timeout");
		serverEvents.put("EVT007", "User logged out");
		serverEvents.put("EVT008", "Server stopped");
		
		serverEvents.put("EVT005.5", "Server stopped");
		
		Iterator<Entry<String, String>> itr = serverEvents.entrySet().iterator();
		
		while(itr.hasNext()) {
			Entry<String, String> entry = itr.next();
			
			System.out.println(entry.getKey() +" "+ entry.getValue());
		}

	}

}
