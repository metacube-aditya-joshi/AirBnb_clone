package com.aditya.airbnb.entity;

import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class HotelContactInfo {
	private String adderess;
	private String phoneNumber;
	private String email;
	private String location;
}
