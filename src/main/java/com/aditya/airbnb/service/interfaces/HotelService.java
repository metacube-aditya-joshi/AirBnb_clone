package com.aditya.airbnb.service.interfaces;

import com.aditya.airbnb.dto.HotelDto;
import com.aditya.airbnb.dto.HotelInfoDto;

public interface HotelService {
	HotelDto createNewHotel(HotelDto hotelDto);

	HotelDto getHotelById(Long id);

	HotelDto updateHotelById(Long id, HotelDto hotelDto);

	void deleteHotelById(Long id);

	void activateHotel(long id);

	HotelInfoDto getHotelInfoById(Long hotelId);
}
