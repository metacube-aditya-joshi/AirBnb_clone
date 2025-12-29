package com.aditya.airbnb.dto;

import com.aditya.airbnb.entity.HotelContactInfo;

import lombok.Data;

@Data
public class HotelDto {
	String name;
	Long id;
	String city;
	String[] photos;
	String[] amenities;
	HotelContactInfo contactInfo;
	Boolean active;
}
