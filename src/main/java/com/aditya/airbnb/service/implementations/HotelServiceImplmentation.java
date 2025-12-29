package com.aditya.airbnb.service.implementations;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.aditya.airbnb.dto.HotelDto;
import com.aditya.airbnb.dto.HotelInfoDto;
import com.aditya.airbnb.dto.RoomDto;
import com.aditya.airbnb.entity.HotelManager;
import com.aditya.airbnb.entity.Room;
import com.aditya.airbnb.entity.User;
import com.aditya.airbnb.exception.ResourceNotFoundException;
import com.aditya.airbnb.exception.UnAuthorizedException;
import com.aditya.airbnb.repository.HotelManagerRepository;
import com.aditya.airbnb.service.interfaces.HotelService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor

public class HotelServiceImplmentation implements HotelService {

	private final HotelManagerRepository hotelManagerRepository;
	private final ModelMapper modelMapper;
	private final InventoryServiceImplementation inventoryService;

	@Override
	public HotelDto createNewHotel(HotelDto hotelDto) {
		log.info("Creating new Hotel with name : {}", hotelDto.getName());
		HotelManager hotelManager = modelMapper.map(hotelDto, HotelManager.class);
		log.info("Mapped hotel name: {}", hotelManager.getName());
		hotelManager.setActive(false);
		User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		hotelManager.setOwner(user);
		HotelDto newHotel = modelMapper.map(hotelManagerRepository.save(hotelManager), HotelDto.class);
		log.info("Created new Hotel with id : {}", newHotel);

		return newHotel;
	}

	@Override
	public HotelDto getHotelById(Long id) {
		log.info("getting  Hotel with id : {}", id);

		HotelManager hotel = hotelManagerRepository.findById(id).orElseThrow(
				() -> new ResourceNotFoundException("Cannot find hotel with id : {}" + id));
		User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (!user.equals(hotel.getOwner())) {
			throw new UnAuthorizedException("This user doenot own this hotel with id " + id);
		}

		return modelMapper.map(hotel, HotelDto.class);

	}

	@Override
	public HotelDto updateHotelById(Long id, HotelDto hotelDto) {
		log.info("updating the hotel fields : ", hotelDto);
		HotelManager hotelManager = modelMapper.map(hotelDto, HotelManager.class);
		User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (!user.equals(hotelManager.getOwner())) {
			throw new UnAuthorizedException("This user doenot own this hotel with id " + id);
		}
		hotelManager.setId(id);
		hotelManager.setActive(false);
		hotelManagerRepository.save(hotelManager);
		return modelMapper.map(hotelManager, HotelDto.class);
	}

	@Override
	public void deleteHotelById(Long id) {
		HotelManager hotel = hotelManagerRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Cannot find hotel with id : {}" + id));

		for (Room room : hotel.getRooms()) {
			inventoryService.deleteFutureInventories(room);
		}

		hotelManagerRepository.deleteById(id);

	}

	@Override
	@Transactional
	public void activateHotel(long id) {
		log.info("Activating hotel with id {}", id);
		HotelManager hotel = hotelManagerRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Cannot find hotel with id : {}" + id));
		User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (!user.equals(hotel.getOwner())) {
			throw new UnAuthorizedException("This user doenot own this hotel with id " + id);
		}

		hotel.setActive(true);
		for (Room room : hotel.getRooms()) {
			inventoryService.initalizeRoomForAYear(room);
		}

	}

	@Override
	public HotelInfoDto getHotelInfoById(Long hotelId) {
		HotelManager hotel = hotelManagerRepository.findById(hotelId)
				.orElseThrow(() -> new ResourceNotFoundException("Cannot find hotel with id : {}" + hotelId));
		List<RoomDto> rooms = hotel.getRooms().stream().map((element) -> modelMapper.map(element, RoomDto.class))
				.toList();
		return new HotelInfoDto(modelMapper.map(hotel, HotelDto.class), rooms);
	}

}
