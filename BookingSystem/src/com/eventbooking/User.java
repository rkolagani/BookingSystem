package com.eventbooking;

import java.util.List;

public class User {
//	o	User: Represents a user with attributes: 
//			userId, name, email, and a list of booked tickets.
	
	private int userId;
	private String name;
	private String email;
	private List<Ticket> bookedTickets;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public List<Ticket> getBookedTickets() {
		return bookedTickets;
	}
	public void setBookedTicekts(List<Ticket> bookedTickets) {
		this.bookedTickets = bookedTickets;
	}


}
