package com.kodewala.TreeSetCompare;

import java.util.Set;
import java.util.TreeSet;

public class DriverCompareTo {

	public static void main(String[] args) {
		Product p1 = new Product("iphone18", "electronic");
		Product p2 = new Product("iphone18", "electronic");
		Product p3 = new Product("iphone18", "aelectronic");
		Product p4 = new Product("samsung20", "electronic");
		Product p5 = new Product("lg23", "electronic");
		Product p6 = new Product("zylo", "electronic");
		
		Set<Product> products = new TreeSet<Product>(); //treeset will be compare Objects.
		products.add(p1);
		products.add(p2);
		products.add(p3);
		products.add(p4);
		products.add(p5);
		products.add(p6);
		
		//System.out.println(products); // print the product OR?
		
		for(Product p : products) {
			System.out.println(p.itemName +" "+ p.type);
		}

	}

}
