package com.eventbooking;

import java.time.LocalDate;
import java.util.Date;

public class Ticket {
	
//	o	Ticket: Represents a ticket booked by a user, including: 
//			ticketId, event, user, bookingDate, and price.
	 private User user;
	 private int ticketId;
	 private LocalDate bookingDate;
	 private double price;
	 public User getUser() {
		 return user;
	 }
	 public void setUser(User user) {
		 this.user = user;
	 }
	 public int getTicketId() {
		 return ticketId;
	 }
	 public void setTicketId(int ticketId) {
		 this.ticketId = ticketId;
	 }
	 public LocalDate getBookingDate() {
		 return bookingDate;
	 }
	 public void setBookingDate(LocalDate localDate) {
		 this.bookingDate = localDate;
	 }
	 public double getPrice() {
		 return price;
	 }
	 public void setPrice(double price) {
		 this.price = price;
	 }


}
