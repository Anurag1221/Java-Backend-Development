package com.kodewala.practice;

import java.util.LinkedList;

public class CloudRequestMonitor {

	public static void main(String[] args) {
		// 1. Create a LinkedList of request IDs
		LinkedList<String> requestIds = new LinkedList<>();

		// 2. Add 7 request IDs
		requestIds.add("REQ1001");
		requestIds.add("REQ1002");
		requestIds.add("REQ1003");
		requestIds.add("REQ1004");
		requestIds.add("REQ1005");
		requestIds.add("REQ1003");
		requestIds.add("REQ1006");
		requestIds.add("REQ1001");
		requestIds.add("REQ1007");
		
		System.out.println(requestIds);
		
		 System.out.println("First Request: " + requestIds.peekFirst());
		 requestIds.clear();
		boolean empty = requestIds.isEmpty();
		
		System.out.println(empty);
		
		

	}

}
