package com.kodewala.practice;

import java.util.LinkedList;

public class RailwayWaitlistManager {

	public static void main(String[] args) {
		
		// 1. Create a LinkedList of passenger booking IDs
        LinkedList<String> bookingIds = new LinkedList<>();

        // 2. Add 6 booking IDs
        bookingIds.add("PNR1001");
        bookingIds.add("PNR1002");
        bookingIds.add("PNR1003");
        bookingIds.add("PNR1004");
        bookingIds.add("PNR1005");
        bookingIds.add("PNR1006");
        
        bookingIds.removeFirst();
        bookingIds.removeLast();
        
        boolean contain =  bookingIds.contains("PNR1001");
        
        System.out.println(bookingIds);
		System.out.println(contain);

	}

}
