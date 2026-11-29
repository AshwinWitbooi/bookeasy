package com.example.bookeasy.controller.model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.Nullable;

import com.example.bookeasy.controller.dto.CreateBookingRequest;

public class CreateBookingForm {

	private String customerName;

	private String customerEmail;

	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	private LocalDate bookingDate;

	private String bookingTime;

	private String venue;

	private @Nullable String description;

	private CreateBookingRequest.StatusEnum status = CreateBookingRequest.StatusEnum.PENDING;

	public CreateBookingForm() {
		super();
	}

	public CreateBookingForm(
			String customerName,
			String customerEmail,
			LocalDate bookingDate,
			String bookingTime) {
		this.customerName = customerName;
		this.customerEmail = customerEmail;
		this.bookingDate = bookingDate;
		this.bookingTime = bookingTime;
	}

	public CreateBookingForm customerName(String customerName) {
		this.customerName = customerName;
		return this;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public CreateBookingForm customerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
		return this;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public CreateBookingForm bookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
		return this;
	}

	public LocalDate getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}

	public CreateBookingForm bookingTime(String bookingTime) {
		this.bookingTime = bookingTime;
		return this;
	}

	public String getBookingTime() {
		return bookingTime;
	}

	public void setBookingTime(String bookingTime) {
		this.bookingTime = bookingTime;
	}

	public CreateBookingForm venue(String venue) {
		this.venue = venue;
		return this;
	}

	public String getVenue() {
		return venue;
	}

	public void setVenue(String venue) {
		this.venue = venue;
	}

	public CreateBookingForm description(String description) {
		this.description = description;
		return this;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public CreateBookingForm status(CreateBookingRequest.StatusEnum status) {
		this.status = status;
		return this;
	}

	public CreateBookingRequest.StatusEnum getStatus() {
		return status;
	}

	public void setStatus(CreateBookingRequest.StatusEnum status) {
		this.status = status;
	}
}
