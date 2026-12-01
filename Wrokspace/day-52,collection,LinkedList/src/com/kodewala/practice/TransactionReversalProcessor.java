package com.kodewala.practice;

import java.util.LinkedList;
import java.util.ListIterator;

public class TransactionReversalProcessor {

	public static void main(String[] args) {
		// 1. Create a LinkedList of transaction IDs
        LinkedList<String> transactionIds = new LinkedList<>();

        // 2. Add 8 transaction IDs
        transactionIds.add("TXN1001");
        transactionIds.add("TXN1002");
        transactionIds.add("TXN1003");
        transactionIds.add("TXN1004");
        transactionIds.add("TXN1005");
        transactionIds.add("TXN1006");
        transactionIds.add("TXN1007");
        transactionIds.add("TXN1008");

        System.out.println("Original Transactions: " + transactionIds);

        // 3. Insert a high-priority transaction at the beginning
        transactionIds.addFirst("HIGH_PRIORITY_TXN");
        
        transactionIds.remove(3);
        
        int index = transactionIds.indexOf("TXN1005");
        
        String transaction = transactionIds.get(3);

        System.out.println("Transaction at Index 3: " + transaction);

        ListIterator<String> listIterator = transactionIds.listIterator();

        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }
	}

}
