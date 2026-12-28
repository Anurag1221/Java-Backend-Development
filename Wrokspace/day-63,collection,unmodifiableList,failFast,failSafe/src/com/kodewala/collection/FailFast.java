package com.kodewala.collection;
//fail fast
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FailFast {

	public static void main(String[] args) {
		List<String> list = new ArrayList<String>();
		list.add("Dehli");
		list.add("Bangalore");
		list.add("Gurugram");
		list.add("Ahmedabad"); //modCount = 4, expectedModCount = 4
		
		Iterator<String> itr = list.iterator();
		while(itr.hasNext()) {
			
			String element = itr.next();
			
			//remove the element at index 2nd
			list.remove(2); // modCount = 5
			//list.set(2, "hello");
			
			System.out.println(element);
		}

	}

}
