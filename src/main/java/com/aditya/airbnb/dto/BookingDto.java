package com.aditya.airbnb.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

import com.aditya.airbnb.entity.enums.BookingStatus;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;

@Data
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookingDto {
	Long id;
	BookingStatus status;
	Integer roomsCount;
	LocalDate checkInDate;
	LocalDate checkOuDate;
	LocalDateTime createdAt;
	LocalDateTime updatedAt;
	Set<GuestDto> guests;

}
