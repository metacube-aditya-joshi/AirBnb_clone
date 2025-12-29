package com.aditya.airbnb.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.airbnb.dto.BookingDto;
import com.aditya.airbnb.dto.BookingRequest;
import com.aditya.airbnb.dto.GuestDto;
import com.aditya.airbnb.service.interfaces.BookingService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class HotelBookingController {

	private final BookingService bookingService;

	@PostMapping("/init")
	public ResponseEntity<BookingDto> initaliseBooking(@RequestBody BookingRequest bookingRequest) {
		return ResponseEntity.ok(bookingService.initialiseBooking(bookingRequest));
	}

	@PostMapping("/{bookingId}/addGuests")
	public ResponseEntity<BookingDto> addGuests(@PathVariable Long bookingId,
			@RequestBody List<GuestDto> guestDtoList) {

		return ResponseEntity.ok(bookingService.addGuests(bookingId, guestDtoList));
	}

	@PostMapping("/{bookingId}/payments")
	public ResponseEntity<Map<String,String>> initatePayment (@PathVariable Long bookingId)
		 {
			String sessionUrl = bookingService.initiatePayments(bookingId);

	return ResponseEntity.ok(Map.of("sessionUrl",sessionUrl));
}

}
