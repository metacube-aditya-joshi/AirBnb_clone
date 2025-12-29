package com.aditya.airbnb.dto;

import java.math.BigDecimal;
import java.util.List;

import lombok.Data;

@Data
public class RoomDto {
	Long id;
	BigDecimal basePrice;
	List<String> photos;
	List<String> amenities;
	Integer totalCount;
	Integer capacity;
	String type;
}
