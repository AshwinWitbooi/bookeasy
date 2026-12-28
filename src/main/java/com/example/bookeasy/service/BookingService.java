package com.example.bookeasy.service;

import java.time.format.DateTimeParseException;

import com.example.bookeasy.controller.dto.CreateBookingRequest;
import com.example.bookeasy.controller.model.CreateBookingForm;
import com.example.bookeasy.entities.Booking;
import com.example.bookeasy.entities.Booking.BookingStatus;
import com.example.bookeasy.exception.RestAPIException;
import com.example.bookeasy.exception.UiException;
import com.example.bookeasy.mapper.BookingMapper;
import com.example.bookeasy.repository.BookingRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookingService {

	private final BookingRepository bookingRepository;
	private final BookingMapper bookingMapper;

	public BookingService(BookingRepository bookingRepository) {
		this.bookingRepository = bookingRepository;
		this.bookingMapper = new BookingMapper();
	}

	@Transactional
	public com.example.bookeasy.controller.dto.Booking createBooking(CreateBookingRequest request) {
		try {
			Booking booking = bookingMapper.toEntity(request);
			if (booking.getStatus() == null) {
				booking.setStatus(BookingStatus.CONFIRMED);
			}

			Booking persistedBooking = bookingRepository.save(booking);
			return bookingMapper.toDto(persistedBooking);
		} catch (DateTimeParseException exception) {
			RestAPIException restException = new RestAPIException(
					HttpStatus.BAD_REQUEST,
					"INVALID_REQUEST",
					"Invalid booking date or time.");
			restException.initCause(exception);
			throw restException;
		} catch (DataAccessException exception) {
			RestAPIException restException = new RestAPIException(
					HttpStatus.INTERNAL_SERVER_ERROR,
					"SERVER_ERROR",
					"Unable to process booking request.");
			restException.initCause(exception);
			throw restException;
		}
	}

	@Transactional
	public com.example.bookeasy.controller.model.Booking createBooking(CreateBookingForm form) {
		try {
			Booking booking = bookingMapper.toEntity(form);
			if (booking.getStatus() == null) {
				booking.setStatus(BookingStatus.CONFIRMED);
			}

			Booking persistedBooking = bookingRepository.save(booking);
			return bookingMapper.toModel(persistedBooking);
		} catch (DateTimeParseException exception) {
			UiException uiException = new UiException("Incorrect date format issue. Please contect administartor.", "Date Format Error");
			uiException.initCause(exception);
			throw uiException;
		} catch (DataAccessException exception) {
			UiException uiException = new UiException("Unable to process booking request.Please contact administrator if error persists.", "SERVER_ERROR");
			uiException.initCause(exception);
			throw uiException;

		}
	}

	@Transactional(readOnly = true)
	public com.example.bookeasy.controller.dto.Booking getBookingByReferenceNumber(String bookingReferenceNumber) {
		Booking booking = bookingRepository.findByBookingReferenceNumber(bookingReferenceNumber).orElseThrow(
			() -> new RestAPIException(
				HttpStatus.NOT_FOUND,
				"BOOKING_NOT_FOUND",
				"Booking with reference number " + bookingReferenceNumber + " not found.")
		);
		return bookingMapper.toDto(booking);
	}

	@Transactional(readOnly = true)
	public com.example.bookeasy.controller.model.Booking getUIBookingByReferenceNumber(String bookingReferenceNumber) {
		Booking booking = bookingRepository.findByBookingReferenceNumber(bookingReferenceNumber).orElseThrow(
			() -> new UiException(
				"Booking with reference number " + bookingReferenceNumber + " not found.",
				"BOOKING NOT FOUND")
		);
		return bookingMapper.toModel(booking);
	}

	@Transactional(readOnly = true)
	public com.example.bookeasy.controller.dto.BookingList getApiBookingList(String customerEmail) {
		return bookingMapper.bookingListToDto(bookingRepository.findByCustomerEmail(customerEmail));
	}

	@Transactional(readOnly = true)
	public com.example.bookeasy.controller.model.BookingList getModelBookingList(String customerEmail) {
		return bookingMapper.bookingListToModel(bookingRepository.findByCustomerEmail(customerEmail));
	}

	@Transactional(readOnly = true)
	public java.util.List<com.example.bookeasy.controller.dto.Booking> getBookingsByCustomerEmail(String customerEmail) {
		java.util.List<Booking> bookings = bookingRepository.findByCustomerEmail(customerEmail);
		return bookings.isEmpty() ? null : bookings.stream().map(bookingMapper::toDto).toList();
	}
}
