package com.aditya.airbnb.service.implementations;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.aditya.airbnb.dto.HotelPriceDto;
import com.aditya.airbnb.dto.HotelPriceResponseDto;
import com.aditya.airbnb.dto.HotelSearchRequest;
import com.aditya.airbnb.entity.Invetory;
import com.aditya.airbnb.entity.Room;
import com.aditya.airbnb.repository.HotelMinPriceRepositiory;
import com.aditya.airbnb.repository.InventoryRepository;
import com.aditya.airbnb.repository.RoomRepository;
import com.aditya.airbnb.service.interfaces.InventoryService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class InventoryServiceImplementation implements InventoryService {

	private final InventoryRepository inventoryRepository;
	private final HotelMinPriceRepositiory hotelMinPriceRepositiory;
	private final RoomRepository roomRepository;
    private final ModelMapper modelMapper;

	@Override
	public void initalizeRoomForAYear(Room room) {
		LocalDate today = LocalDate.now();
		LocalDate enDate = today.plusYears(1);
		for (; today.isAfter(enDate); today = today.plusDays(1)) {
			Invetory inventory = Invetory.builder().hotel(room.getHotel()).room(room).reservedCount(0).bookedCount(0)
					.city(room.getHotel().getCity()).date(today).price(room.getBasePrice()).surgeFactor(BigDecimal.ONE)
					.totalCount(room.getTotalCount()).closed(false).build();

			inventoryRepository.save(inventory);
		}
	}

	@Override
	public void deleteFutureInventories(Room room) {
		LocalDate today = LocalDate.now();
		inventoryRepository.deleteByDateAfterAndRoom(today, room);
	}

	@Override
	public Page<HotelPriceResponseDto> searchHotels(HotelSearchRequest hotelSearchRequest) {

		Pageable pageable = PageRequest.of(hotelSearchRequest.getPage(), hotelSearchRequest.getSize());

		long dateCount = ChronoUnit.DAYS.between(hotelSearchRequest.getCheckInDate(),
				hotelSearchRequest.getCheckOutDate()) + 1;

				Page<HotelPriceDto> hotelPage =
                hotelMinPriceRepositiory.findHotelsWithAvailableInventory(hotelSearchRequest.getCity(),
                hotelSearchRequest.getCheckInDate(), hotelSearchRequest.getCheckOutDate(), hotelSearchRequest.getRoomCount(),
                dateCount, pageable);

        return hotelPage.map(hotelPriceDto -> {
            HotelPriceResponseDto hotelPriceResponseDto = modelMapper.map(hotelPriceDto.getHotel(), HotelPriceResponseDto.class);
            hotelPriceResponseDto.setPrice(hotelPriceDto.getPrice());
            return hotelPriceResponseDto;
        });
	}
}