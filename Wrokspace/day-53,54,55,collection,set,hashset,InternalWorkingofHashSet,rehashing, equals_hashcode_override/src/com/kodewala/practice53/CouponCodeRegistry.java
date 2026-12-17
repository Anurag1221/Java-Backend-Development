package com.kodewala.practice53;

import java.util.HashSet;

public class CouponCodeRegistry {

	public static void main(String[] args) {
		// 1. Create a HashSet of coupon codes
		HashSet<String> couponCodes = new HashSet<String>();

		// 2. Add 6 coupon codes
		couponCodes.add("SAVE10");
		couponCodes.add("FLAT20");
		couponCodes.add("WELCOME50");
		couponCodes.add("NEWUSER15");
		couponCodes.add("FESTIVE30");
		couponCodes.add("MEGA40");
		
		couponCodes.add("WELCOME50");
		boolean b = couponCodes.contains("NEWUSER50");
		
		System.out.println(couponCodes);
		System.out.println(b);
		
		// 5. Remove an expired coupon code
        couponCodes.remove("WELCOME50");
        System.out.println(couponCodes);
		

	}

}
