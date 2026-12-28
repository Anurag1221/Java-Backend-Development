package com.kodewala.map.practice;

//import java.security.DrbgParameters.Capability;
import java.util.LinkedHashMap;
import java.util.Map;

class ViewedItem {
	String itemId;
	String itemName;
	String category;
	double price;

	public ViewedItem(String itemId, String itemName, String category, double price) {
		super();
		this.itemId = itemId;
		this.itemName = itemName;
		this.category = category;
		this.price = price;
	}

	@Override
	public String toString() {

		return this.itemId + " " + this.itemName + " " + this.category + " " + this.price;
	}

}

public class RecentlyViewedCacheManager {

	public static void main(String[] args) {
		LinkedHashMap<String, ViewedItem> viewedItems = new LinkedHashMap<String, ViewedItem>(16, 0.75f, true) {

			//removes the least recently accessed item
			@Override
			protected boolean removeEldestEntry(Map.Entry<String, ViewedItem> eldest) {
				return size() > 5;
			}

		};

		viewedItems.put("I001", new ViewedItem("I001", "Laptop", "Electronics", 899.99));
		viewedItems.put("I002", new ViewedItem("I002", "Headphones", "Electronics", 79.99));
		viewedItems.put("I003", new ViewedItem("I003", "T-Shirt", "Clothing", 19.99));
		viewedItems.put("I004", new ViewedItem("I004", "Sneakers", "Footwear", 89.99));
		viewedItems.put("I005", new ViewedItem("I005", "Smartwatch", "Electronics", 199.99));

		System.out.println("Initial order " + viewedItems.keySet());

		ViewedItem item = viewedItems.get("I002");
		System.out.println("Viewed item " + item);
		System.out.println("After get() " + viewedItems.keySet());

		// Insert sixth item
		viewedItems.put("I006", new ViewedItem("I006", "Mouse", "Electronics", 29.99));
		
		System.out.println("After insertion " + viewedItems.keySet());
        System.out.println("Size " + viewedItems.size());
        
     // View I003 again
        viewedItems.get("I003");
        System.out.println("After viewing I003 " + viewedItems.keySet());


	}

}
