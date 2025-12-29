package com.aditya.airbnb.service.interfaces;

import java.util.List;

import org.springframework.stereotype.Service;

import com.aditya.airbnb.dto.RoomDto;

@Service
public interface RoomService {
	RoomDto createNewRoom(RoomDto roomDto, Long hotelId);

	List<RoomDto> getAllRoomsInHotel(Long hotelId);

	RoomDto getRoomById(Long roomId);

	RoomDto updateRoomById(Long roomId, RoomDto roomDto);

	void deleteRoomByid(Long roomId);

}
