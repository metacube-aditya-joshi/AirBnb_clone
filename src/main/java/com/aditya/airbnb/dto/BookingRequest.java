package com.aditya.airbnb.dto;

import java.time.LocalDate;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookingRequest {
	Long hotelId;
	Long roomId;
	Integer roomCount;
	LocalDate checkInDate;
	LocalDate checkOuDate;
}
