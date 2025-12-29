package com.aditya.airbnb.dto;

import java.util.Set;

import com.aditya.airbnb.entity.Booking;
import com.aditya.airbnb.entity.User;
import com.aditya.airbnb.entity.enums.Gender;
import lombok.Data;

@Data
public class GuestDto {
	private Long id;
	private User user;
	private String name;
	private Gender gender;
	private Integer age;
	private Set<Booking> bookings;
}
