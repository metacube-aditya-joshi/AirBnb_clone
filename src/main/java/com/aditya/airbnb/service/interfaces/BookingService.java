package com.aditya.airbnb.service.interfaces;

import java.util.List;

import com.aditya.airbnb.dto.BookingDto;
import com.aditya.airbnb.dto.BookingRequest;
import com.aditya.airbnb.dto.GuestDto;

public interface BookingService {

	BookingDto initialiseBooking(BookingRequest bookingRequest);

	BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);

    String initiatePayments(Long bookingId);

}
