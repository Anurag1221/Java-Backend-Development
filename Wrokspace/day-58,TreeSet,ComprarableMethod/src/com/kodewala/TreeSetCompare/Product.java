package com.kodewala.TreeSetCompare;

public class Product implements Comparable<Product>{

	String itemName;
	String type;

	public Product(String itemName, String type) {
		super();
		this.itemName = itemName;
		this.type = type;
	}

	@Override
	public int compareTo(Product p) {
//		System.out.println("comparing(new) : " + this.itemName + "against(excisting)" + p.itemName);
//		System.out.println("result is : " + this.itemName.compareTo(p.itemName));
		int result = this.itemName.compareTo(p.itemName);
		if(result == 0) {
			return this.type.compareTo(p.type);
		}
		return this.itemName.compareTo(p.itemName);
	}

}
