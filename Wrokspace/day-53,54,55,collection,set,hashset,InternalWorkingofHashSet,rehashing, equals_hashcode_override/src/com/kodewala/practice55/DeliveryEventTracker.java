package com.kodewala.practice55;

import java.util.HashSet;

public class DeliveryEventTracker {

	public static void main(String[] args) {
		// Initial capacity = 16 -> 32 -> 64
        // Load factor = 0.75
		//threshholD = 12 -> 24 -> 48
        HashSet<String> trackingIds = new HashSet<>(100, 0.75f);

        trackingIds.add("TRK101");
        trackingIds.add("TRK102");
        trackingIds.add("TRK103");
        trackingIds.add("TRK104");
        trackingIds.add("TRK105");
        trackingIds.add("TRK106");
        trackingIds.add("TRK107");
        trackingIds.add("TRK108");
        trackingIds.add("TRK109");
        trackingIds.add("TRK110");
        trackingIds.add("TRK111");
        trackingIds.add("TRK112");
        trackingIds.add("TRK113");
        trackingIds.add("TRK114");
        trackingIds.add("TRK115");
        trackingIds.add("TRK116");
        trackingIds.add("TRK117");
        trackingIds.add("TRK118");
        trackingIds.add("TRK119");
        trackingIds.add("TRK120");
        trackingIds.add("TRK121");
        trackingIds.add("TRK122");
        trackingIds.add("TRK123");
        trackingIds.add("TRK124");
        trackingIds.add("TRK125");
        
        System.out.println(trackingIds);
	}

}
