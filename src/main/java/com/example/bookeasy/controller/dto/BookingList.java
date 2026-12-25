package com.example.bookeasy.controller.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

/**
 * BookingList
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-11-26T20:43:48.292184838+02:00[Africa/Johannesburg]", comments = "Generator version: 7.12.0")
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

	@Valid
	@Schema(name = "bookings", requiredMode = Schema.RequiredMode.REQUIRED)
	@JsonProperty("bookings")
	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}
}
