package com.kodewala.practice53;

import java.util.HashSet;

public class PassengerBookingTracker {

	public static void main(String[] args) {
		
		 // 1. Create a HashSet of booking IDs
        HashSet<String> bookingIds = new HashSet<>();

        // 2. Add 7 booking IDs
        bookingIds.add("BKG101");
        bookingIds.add("BKG102");
        bookingIds.add("BKG103");
        bookingIds.add("BKG104");
        bookingIds.add("BKG105");
        bookingIds.add("BKG106");
        bookingIds.add("BKG107");
        
        //duplicate
        bookingIds.add("BKG103");
        bookingIds.add("BKG104");
        
        System.out.println(bookingIds);
        
        System.out.println("Exist PNR1005: " + bookingIds.contains("PNR1005"));

	}

}
