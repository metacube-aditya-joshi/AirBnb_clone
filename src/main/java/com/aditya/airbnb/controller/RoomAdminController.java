package com.aditya.airbnb.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.airbnb.dto.RoomDto;
import com.aditya.airbnb.service.interfaces.RoomService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin/hotels/{hotelId}/rooms")
public class RoomAdminController {

	private final RoomService roomService;

	@PostMapping("")
	public ResponseEntity<RoomDto> postMethodName(@PathVariable Long hotelId, @RequestBody RoomDto room) {
		RoomDto roomDto = roomService.createNewRoom(room, hotelId);

		return new ResponseEntity<>(roomDto, HttpStatus.CREATED);
	}

	@GetMapping("")
	public ResponseEntity<List<RoomDto>> getAllRoomsInHotel(@PathVariable Long hotelId) {
		return ResponseEntity.ok(roomService.getAllRoomsInHotel(hotelId));
	}

	@GetMapping("/{roomId}")
	public ResponseEntity<RoomDto> getRoomById(@PathVariable Long roomId) {
		return ResponseEntity.ok(roomService.getRoomById(roomId));
	}

	// @PMapping("/{id}")
	// public String putMethodName(@PathVariable String id, @RequestBody String
	// entity) {
	// //TODO: process PUT request

	// return entity;
	// }

	@DeleteMapping("/{roomId}")
	public ResponseEntity<Void> deleteRoomById(@PathVariable Long roomId) {
		roomService.deleteRoomByid(roomId);
		return ResponseEntity.noContent().build();
	}

}
