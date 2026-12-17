package com.kodewala.LinkedHashSet.pracice;

import java.util.HashSet;
import java.util.Set;

public class NotificationChannelRegistry {

	public static void main(String[] args) {
		Set<String> notificationChannels = new HashSet<String>();
		// 2. Add notification channels
		notificationChannels.add("Email");
		notificationChannels.add("SMS");
		notificationChannels.add("WhatsApp");
		notificationChannels.add("Push");

		// 3. Add duplicate Email and SMS
		notificationChannels.add("Email");
		notificationChannels.add("SMS");

		// 4. Print the collection
		System.out.println("Notification Channels: " + notificationChannels);

		// 5. Check whether WhatsApp is enabled
		System.out.println("WhatsApp Enabled: " + notificationChannels.contains("WhatsApp"));

		 // 6. Remove SMS
		notificationChannels.remove("SMS");

		// Print updated collection
		System.out.println("Updated Channels: " + notificationChannels);

	}

}
