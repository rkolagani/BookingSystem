package com.eventbooking;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EventBookingSystem {
 
	private final static Map<String, Event> listOfEvents = new HashMap<String, Event>();
	private final static Map<Integer, User> listOfUsers = new HashMap<Integer, User>();
	private final static Map<String, Ticket> listOfTickets = new HashMap<String, Ticket>();
	private final static Map<String, Notification> listOfNotifications = new HashMap<String, Notification>();

	private static List<Event> browseEvents() {
		// AllEvents Info
		return getAllEvents();
	}
 
	// getAllEvents
	private static List<Event> getAllEvents() {
		// TestData - Tickets -
		List<Event> events = new ArrayList<Event>();

		int totalTickets = 50;
		int ticketsPerEvent = 10;
		int ticketIdCounter = 1;

		double basePrice = 15;

		for (int i = 0; i < totalTickets / ticketsPerEvent; i++) {

			Event event = new Event();
			event.setEventId(i + 1);
			event.setEventName("Event-" + (i + 1));
			event.setLocation("random");

			event.setDate(LocalDate.of(2026, 2, 18).plusDays(i));

			List<Ticket> tickets = new ArrayList<>();

			for (int j = 0; j < ticketsPerEvent; j++) {

				Ticket ticket = new Ticket();
				ticket.setTicketId(ticketIdCounter++);

				ticket.setBookingDate(LocalDate.of(2026, 2, 18));

				double price = basePrice * Math.pow(1.10, i);
				price = Math.round(price * 100.0) / 100.0;
				ticket.setPrice(price);

				tickets.add(ticket);
			}

			event.setTotalTickets(tickets);
			events.add(event);
		}
		events.sort(Comparator.comparing(Event::getDate));
		return events;
	}
    
	//Book Event
	private void bookTicket(String userId, String eventId) {
	   User user = 	listOfUsers.get(userId);
	   Event event = listOfEvents.get(eventId);
	   if (listOfTickets.size() ==  0) {
		   Notification notification = new Notification();
		   notification.setNotificationId("1");
		   notification.setMessage("Tickets Sold");
		   notification.setUser(user);
		   notification.setEvent(event);
	   }
	 
	}

	private void cancelTicket() {

	}

	public static void main(String[] args) {

		// TestData - Users
		User user1 = new User();
		user1.setName("John");
		user1.setEmail("john@gmail.com");
		user1.setUserId(1);
		user1.setBookedTicekts(null);
		listOfUsers.put(user1.getUserId(), user1);

		User user2 = new User();
		user2.setName("Mary");
		user2.setEmail("mary@gmail.com");
		user2.setUserId(2);
		user2.setBookedTicekts(null);

		User user3 = new User();
		user3.setName("smith");
		user3.setEmail("smith@gmail.com");
		user3.setUserId(3);
		user3.setBookedTicekts(null);

//		1.	Browse Events:
//		o	Users can view all available events sorted by date.
//		o	Display event details including dynamic ticket prices that increase by 10% for every 10 tickets sold.

		List<Event> eventList = browseEvents();

		// Browse Events by SortDate
		for (Event event : eventList) {

			System.out.println("Event ID      : " + event.getEventId());
			System.out.println("Event Name    : " + event.getEventName());
			System.out.println("Location      : " + event.getLocation());
			System.out.println("Date          : " + event.getDate());

			List<Ticket> tickets = event.getTotalTickets();

			System.out.println("Total Tickets : " + tickets.size());

			if (!tickets.isEmpty()) {
				System.out.println("Ticket Price  : $" + tickets.get(0).getPrice());
			}
		}
 
//		2.	Book Ticket:
//			o	If tickets are available, allow the user to book a ticket.
//			o	The ticket price should be calculated based on the current demand (e.g., 10% increase for every 10 tickets sold).
//			o	Once booked, the number of available tickets should decrease, and the next ticket's price should be updated.
//			o	If an event is sold out, the user should receive a notification.

// 
//		4.	View Booking History:
//			o	Users can view their booking history, including event name, booking date, and ticket price.

	}

}
