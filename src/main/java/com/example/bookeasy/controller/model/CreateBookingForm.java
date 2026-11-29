package com.example.bookeasy.controller.model;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.lang.Nullable;

import com.example.bookeasy.controller.dto.CreateBookingRequest;

public class CreateBookingForm {

	@NotNull(message = "Customer name is required")
	@Size(min = 2, max = 150)
	private String customerName;

	@NotNull(message = "Customer email is required")
	@Size(max = 254)
	@Email
	private String customerEmail;

	@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	@NotNull(message = "Booking date is required")
	private LocalDate bookingDate;

	@NotNull(message = "Booking time is required")
	@Pattern(regexp = "^(?:[01]\\d|2[0-3]):[0-5]\\d$")
	private String bookingTime;

	@NotNull(message = "Venue is required")
	@Size(min = 2, max = 255)
	private String venue;

	@Size(max = 1000)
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
