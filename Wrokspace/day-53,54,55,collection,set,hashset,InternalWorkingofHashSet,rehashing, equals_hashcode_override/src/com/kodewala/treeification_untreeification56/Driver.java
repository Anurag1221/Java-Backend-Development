package com.kodewala.treeification_untreeification56;

import java.util.HashSet;
import java.util.Set;

public class Driver {

	public static void main(String[] args) {

        Customer1 customer1 = new Customer1("Anurag", "Ramtekkar", "anurag@gmail.com");
        Customer1 customer2 = new Customer1("Rahul", "Sharma", "rahul@gmail.com");
        Customer1 customer3 = new Customer1("Anurag", "Ramtekkar", "anurag@gmail.com");
        Customer1 customer4 = new Customer1("Priya", "Verma", "priya@gmail.com");
        Customer1 customer5 = new Customer1("Amit", "Patel", "amit@gmail.com");
        Customer1 customer6 = new Customer1("Sneha", "Joshi", "sneha@gmail.com");
        Customer1 customer7 = new Customer1("Rahul", "Sharma", "rahul@gmail.com");
        Customer1 customer8 = new Customer1("Neha", "Gupta", "neha@gmail.com");
        Customer1 customer9 = new Customer1("Vikram", "Singh", "vikram@gmail.com");

        System.out.println(customer1.equals(customer3) + " "
                + customer1.hashCode() + " " + customer3.hashCode());

        Set<Customer1> set = new HashSet<Customer1>(64);

        set.add(customer1);
        set.add(customer2);
        set.add(customer3);
        set.add(customer4);
        set.add(customer5);
        set.add(customer6);
        set.add(customer7);
        set.add(customer8);
        set.add(customer9);

        System.out.println(set.size());

	}

}
