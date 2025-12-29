package com.aditya.airbnb.service.implementations;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.aditya.airbnb.dto.RoomDto;
import com.aditya.airbnb.entity.HotelManager;
import com.aditya.airbnb.entity.Room;
import com.aditya.airbnb.entity.User;
import com.aditya.airbnb.exception.ResourceNotFoundException;
import com.aditya.airbnb.exception.UnAuthorizedException;
import com.aditya.airbnb.repository.HotelManagerRepository;
import com.aditya.airbnb.repository.RoomRepository;
import com.aditya.airbnb.service.interfaces.RoomService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class RoomServiceImplemntation implements RoomService {

	private final RoomRepository roomRepository;
	private final ModelMapper modelMapper;
	private final InventoryServiceImplementation inventoryService;
	private final HotelManagerRepository hotelManagerRepository;

	@Override
	public RoomDto createNewRoom(RoomDto roomDto, Long hotelId) {
		HotelManager hotel = hotelManagerRepository.findById(hotelId)
				.orElseThrow(() -> new ResourceNotFoundException("Hotel with id {} is not found" + hotelId));
		User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (!user.equals(hotel.getOwner())) {
			throw new UnAuthorizedException("This user doenot own this hotel with id " + hotelId);
		}

		Room room = modelMapper.map(roomDto, Room.class);
		room.setHotel(hotel);
		if (hotel.getActive()) {
			inventoryService.initalizeRoomForAYear(room);
		}
		return modelMapper.map(roomRepository.save(room), RoomDto.class);
	}

	@Override
	public List<RoomDto> getAllRoomsInHotel(Long hotelId) {
		HotelManager hotel = hotelManagerRepository.findById(hotelId)
				.orElseThrow(() -> new ResourceNotFoundException("Hotel with id {} is not found" + hotelId));
		User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		if (!user.equals(hotel.getOwner())) {
			throw new UnAuthorizedException("This user doenot own this hotel with id " + hotelId);
		}

		return hotel.getRooms().stream().map((element) -> modelMapper.map(element, RoomDto.class))
				.collect(Collectors.toList());
	}

	@Override
	public RoomDto getRoomById(Long roomId) {
		return modelMapper.map(roomRepository.findById(roomId), RoomDto.class);
	}

	@Override
	public RoomDto updateRoomById(Long roomId, RoomDto roomDto) {
		roomRepository.findById(roomId)
				.orElseThrow(() -> new ResourceNotFoundException("Room with id {} is not found" + roomId));
		Room room = roomRepository.save(modelMapper.map(roomDto, Room.class));
		return modelMapper.map(room, RoomDto.class);
	}

	@Transactional
	@Override
	public void deleteRoomByid(Long roomId) {
		Room room = roomRepository.findById(roomId)
				.orElseThrow(() -> new ResourceNotFoundException("Room with id {} is not found" + roomId));
				User user = (User)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				if(!user.equals(room.getHotel().getOwner())){
					throw new UnAuthorizedException("This user doenot own this room with id "+roomId);
				}
		
		inventoryService.deleteFutureInventories(room);
		roomRepository.deleteById(roomId);

	}

}
