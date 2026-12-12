package com.example.bookeasy.controller.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import com.example.bookeasy.entities.Booking.BookingStatus;

public class Booking {

	private Long id;
	private String bookingReferenceNumber;
	private String customerName;
	private String customerEmail;
	private LocalDate bookingDate;
	private LocalTime bookingTime;
	private String venue;
	private String description;
	private BookingStatus status;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;

	public Booking() {
		super();
	}

	public Booking id(Long id) {
		this.id = id;
		return this;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Booking bookingReferenceNumber(String bookingReferenceNumber) {
		this.bookingReferenceNumber = bookingReferenceNumber;
		return this;
	}

	public String getBookingReferenceNumber() {
		return bookingReferenceNumber;
	}

	public void setBookingReferenceNumber(String bookingReferenceNumber) {
		this.bookingReferenceNumber = bookingReferenceNumber;
	}

	public Booking customerName(String customerName) {
		this.customerName = customerName;
		return this;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public Booking customerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
		return this;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public Booking bookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
		return this;
	}

	public LocalDate getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}

	public Booking bookingTime(LocalTime bookingTime) {
		this.bookingTime = bookingTime;
		return this;
	}

	public LocalTime getBookingTime() {
		return bookingTime;
	}

	public void setBookingTime(LocalTime bookingTime) {
		this.bookingTime = bookingTime;
	}

	public Booking venue(String venue) {
		this.venue = venue;
		return this;
	}

	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public Booking description(String description) {
		this.description = description;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Booking status(BookingStatus status) {
		this.status = status;
		return this;
	}

	public BookingStatus getStatus() {
		return status;
	}

	public void setStatus(BookingStatus status) {
		this.status = status;
	}

	public Booking createdAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
		return this;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public Booking updatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
		return this;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}
}
