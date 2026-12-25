package com.example.bookeasy.controller.model;

import java.util.List;

public class BookingList {

	private List<Booking> bookings;

	public BookingList() {
		super();
	}

	public BookingList(List<Booking> bookings) {
		this.bookings = bookings;
	}

	public BookingList bookings(List<Booking> bookings) {
		this.bookings = bookings;
		return this;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}
}
