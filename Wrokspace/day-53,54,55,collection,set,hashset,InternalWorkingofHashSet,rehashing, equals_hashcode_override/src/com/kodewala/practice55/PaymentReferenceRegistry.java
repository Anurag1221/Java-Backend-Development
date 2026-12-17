package com.kodewala.practice55;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

//if 2 objects meaningfulysame//equals that object hashcode must be same.
//if 2 different objects having same hash code that object may/may not be equals.
class Override1 {

	String transactionId;
	String gatewayName;

	public Override1(String transactionId, String gatewayName) {
		super();
		this.transactionId = transactionId;
		this.gatewayName = gatewayName;
	}

	@Override
	public boolean equals(Object obj) {

		Override1 o2 = (Override1) obj;
		return o2.transactionId.equals(this.transactionId) && o2.gatewayName.equals(this.gatewayName);
	}
	
	@Override
	public int hashCode() {
		
		return Objects.hash(this.transactionId,this.gatewayName);
	}

}

public class PaymentReferenceRegistry {

	public static void main(String[] args) {

		Override1 o1 = new Override1("TR101", "Creditcard");
		Override1 o2 = new Override1("TR101", "Creditcard");

		System.out.println(o1.equals(o2) + " " + o1.hashCode() + " " + o2.hashCode());

		Set<Override1> set = new HashSet<Override1>();
		set.add(o1);
		set.add(o2);

	}

}
