package com.eventbooking;

import java.time.LocalDate;
import java.util.List;

public class Event {
 
	private int eventId;
	private String eventName;
	private String location;
	private LocalDate date;
	private List<Ticket> totalTickets;
	private List<Ticket> availableTickets;
	private double baseProce;
	private int priceMultiplier;
	public int getEventId() {
		return eventId;
	}
	public void setEventId(int eventId) {
		this.eventId = eventId;
	}
	public String getEventName() {
		return eventName;
	}
	public void setEventName(String eventName) {
		this.eventName = eventName;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public LocalDate getDate() {
		return date;
	}
	public void setDate(LocalDate localDate) {
		this.date = localDate;
	}
	public List<Ticket> getTotalTickets() {
		return totalTickets;
	}
	public void setTotalTickets(List<Ticket> totalTickets) {
		this.totalTickets = totalTickets;
	}
	public List<Ticket> getAvailableTickets() {
		return availableTickets;
	}
	public void setAvailableTickets(List<Ticket> availableTickets) {
		this.availableTickets = availableTickets;
	}
	public double getBaseProce() {
		return baseProce;
	}
	public void setBaseProce(double baseProce) {
		this.baseProce = baseProce;
	}
	public int getPriceMultiplier() {
		return priceMultiplier;
	}
	public void setPriceMultiplier(int priceMultiplier) {
		this.priceMultiplier = priceMultiplier;
	}
	

}
