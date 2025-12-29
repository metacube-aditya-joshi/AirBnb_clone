package com.aditya.airbnb.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.airbnb.dto.HotelDto;
import com.aditya.airbnb.service.interfaces.HotelService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/admin/hotels")
public class HotelManagerController {
	private final HotelService hotelService;

	@PostMapping()
	public ResponseEntity<HotelDto> createNewHotel(@RequestBody HotelDto hotelDto) {
		log.info(("Attempting to create a new hotel with : " + hotelDto));
		HotelDto hotel = hotelService.createNewHotel(hotelDto);
		return new ResponseEntity<>(hotel, HttpStatus.CREATED);
	}

	@GetMapping("/{hotelId}")
	public ResponseEntity<HotelDto> getHotelById(@PathVariable Long hotelId) {
		HotelDto hotelDto = hotelService.getHotelById(hotelId);
		return ResponseEntity.ok(hotelDto);
	}

	@PutMapping("/{hotelId}")
	public ResponseEntity<HotelDto> updateHotelById(@PathVariable Long hotelId, @RequestBody HotelDto hotelDto) {
		HotelDto hotel = hotelService.updateHotelById(hotelId, hotelDto);
		return ResponseEntity.ok(hotel);
	}

	@DeleteMapping("/{hotelId}")
	public ResponseEntity<Void> deleteHotelById(@PathVariable Long hotelId) {
		hotelService.deleteHotelById(hotelId);
		return ResponseEntity.noContent().build();
	}

	@PatchMapping("/{hotelId}")
	public ResponseEntity<Void> activateHotel(@PathVariable Long hotelId) {
		hotelService.activateHotel(hotelId);
		return ResponseEntity.noContent().build();
	}
}
