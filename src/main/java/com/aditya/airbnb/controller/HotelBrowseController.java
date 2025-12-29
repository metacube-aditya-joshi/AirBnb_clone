package com.aditya.airbnb.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.airbnb.dto.HotelInfoDto;
import com.aditya.airbnb.dto.HotelPriceDto;
import com.aditya.airbnb.dto.HotelPriceResponseDto;
import com.aditya.airbnb.dto.HotelSearchRequest;
import com.aditya.airbnb.service.interfaces.HotelService;
import com.aditya.airbnb.service.interfaces.InventoryService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RequiredArgsConstructor
@RestController
@RequestMapping("/hotels")
public class HotelBrowseController {

	private final InventoryService inventoryService;
	private final HotelService hotelService;

	@GetMapping("/search")
	public ResponseEntity<Page<HotelPriceResponseDto>> searchHotels(@RequestParam HotelSearchRequest hotelSearchRequest) {

		var page = inventoryService.searchHotels(hotelSearchRequest);
		return ResponseEntity.ok(page);
	}

	@GetMapping("/{hotelId}/info")
	public ResponseEntity<HotelInfoDto> getHotelInfo(@PathVariable Long hotelId) {

		return ResponseEntity.ok(hotelService.getHotelInfoById(hotelId));
	}

}
