package com.aditya.airbnb.service.interfaces;

import org.springframework.data.domain.Page;


import com.aditya.airbnb.dto.HotelPriceResponseDto;
import com.aditya.airbnb.dto.HotelSearchRequest;
import com.aditya.airbnb.entity.Room;

public interface InventoryService {

	void initalizeRoomForAYear(Room room);

	void deleteFutureInventories(Room room);

	Page<HotelPriceResponseDto> searchHotels(HotelSearchRequest hotelSearchRequest);
}
