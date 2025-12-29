package com.aditya.airbnb.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class HotelSearchRequest {
	private String city;
	private LocalDate checkInDate;
	private LocalDate checkOutDate;
	private Integer roomCount;

	private Integer page = 0;
	private Integer size = 10;
}
