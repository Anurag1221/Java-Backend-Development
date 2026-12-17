package com.kodewala.practice56;

import java.util.HashSet;
import java.util.Set;

class Coupon {

	String couponCode;
	double discountPercentage;
	String campaignName;

	public Coupon(String couponCode, double discountPercentage, String campaignName) {
		super();
		this.couponCode = couponCode;
		this.discountPercentage = discountPercentage;
		this.campaignName = campaignName;
	}

	@Override
	public boolean equals(Object obj) {

		Coupon coupon = (Coupon) obj;

		return coupon.couponCode.equals(this.couponCode);
	}

	@Override
	public int hashCode() {

		return this.couponCode.hashCode();
	}

}

public class CouponRegistry {

	public static void main(String[] args) {
		Coupon c1 = new Coupon("WELCOME50", 50, "New User");
		Coupon c2 = new Coupon("welcome50", 50, "New User");
		Coupon c3 = new Coupon("Welcome50", 50, "New User");
		
		Set<Coupon> set = new HashSet<Coupon>();
		set.add(c1);
		set.add(c2);
		set.add(c3);
		
		System.out.println(set.size());

	}

}
