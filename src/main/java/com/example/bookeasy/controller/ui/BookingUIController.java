package com.example.bookeasy.controller.ui;

import jakarta.validation.Valid;
import com.example.bookeasy.controller.model.CreateBookingForm;
import com.example.bookeasy.exception.UiException;
import com.example.bookeasy.service.BookingService;
import com.example.bookeasy.repository.BookingRepository;
import com.example.bookeasy.mapper.BookingMapper;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/ui/bookings")
public class BookingUIController {

	private final BookingService bookingService;
	private final BookingRepository bookingRepository;
	private final BookingMapper bookingMapper;

	public BookingUIController(
			BookingService bookingService,
			BookingRepository bookingRepository,
			BookingMapper bookingMapper) {
		this.bookingService = bookingService;
		this.bookingRepository = bookingRepository;
		this.bookingMapper = bookingMapper;
	}

	@GetMapping("/new")
	public String showCreateBookingForm(Model model) {
		model.addAttribute("createBookingForm", new CreateBookingForm());
		return "bookings/create-booking";
	}

	@PostMapping("/create")
	public String createBooking(
			@Valid @ModelAttribute("createBookingForm") CreateBookingForm form,
			BindingResult bindingResult,
			Model model) {
		if (bindingResult.hasErrors()) {
			return "bookings/create-booking";
		}

		com.example.bookeasy.controller.model.Booking booking = bookingService.createBooking(form);
		model.addAttribute("booking", booking);
		return "bookings/create-booking-success";
	}

	public com.example.bookeasy.controller.dto.BookingList getApiBookingList(String customerEmail) {
		return bookingMapper.bookingListToDto(bookingRepository.findByCustomerEmail(customerEmail));
	}

	public com.example.bookeasy.controller.model.BookingList getModelBookingList(String customerEmail) {
		return bookingMapper.bookingListToModel(bookingRepository.findByCustomerEmail(customerEmail));
	}

	@GetMapping("/retrieve")
	public String showRetrieveBookingForm() {
		return "bookings/retrieve-booking";
	}

	@PostMapping("/retrieve")
	public String retrieveBooking(
			@RequestParam("bookingReference") String bookingReference,
			Model model) {
		model.addAttribute("bookingReference", bookingReference);
		model.addAttribute("booking", bookingService.getUIBookingByReferenceNumber(bookingReference));
		return "bookings/retrieve-booking-result";
	}

	@GetMapping("/main")
	public String showMainPage() {
		return "bookeasy-main";
	}
}
