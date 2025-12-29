package com.aditya.airbnb.service.implementations;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.aditya.airbnb.dto.BookingDto;
import com.aditya.airbnb.dto.BookingRequest;
import com.aditya.airbnb.dto.GuestDto;
import com.aditya.airbnb.entity.Booking;
import com.aditya.airbnb.entity.Guest;
import com.aditya.airbnb.entity.HotelManager;
import com.aditya.airbnb.entity.Invetory;
import com.aditya.airbnb.entity.Room;
import com.aditya.airbnb.entity.User;
import com.aditya.airbnb.entity.enums.BookingStatus;
import com.aditya.airbnb.exception.ResourceNotFoundException;
import com.aditya.airbnb.exception.UnAuthorizedException;
import com.aditya.airbnb.repository.BookingRespository;
import com.aditya.airbnb.repository.GuestRepository;
import com.aditya.airbnb.repository.HotelManagerRepository;
import com.aditya.airbnb.repository.InventoryRepository;
import com.aditya.airbnb.repository.RoomRepository;
import com.aditya.airbnb.service.interfaces.BookingService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class BookingServiceImplementation implements BookingService {

	private final BookingRespository bookingRespository;
	private final HotelManagerRepository hotelManagerRepository;
	private final RoomRepository roomRepository;
	private final InventoryRepository inventoryRepository;
	private final ModelMapper modelMapper;
	private final GuestRepository guestRepository;

	@Override
	@Transactional
	public BookingDto initialiseBooking(BookingRequest bookingRequest) {

		log.info("Inialising booking for hotel :{} room :{} , data :{}-{}", bookingRequest.getHotelId(),
				bookingRequest.getRoomId(), bookingRequest.getCheckInDate(), bookingRequest.getCheckOuDate());

		HotelManager hotel = hotelManagerRepository.findById(bookingRequest.getHotelId()).orElseThrow(
				() -> new ResourceNotFoundException("Hotel not Found with id : " + bookingRequest.getHotelId()));

		Room room = roomRepository.findById(bookingRequest.getRoomId()).orElseThrow(
				() -> new ResourceNotFoundException("Room not Found with id : " + bookingRequest.getRoomId()));

		List<Invetory> invetoryList = inventoryRepository.findAndLockAvailableInventory(room.getId(),
				bookingRequest.getCheckInDate(), bookingRequest.getCheckOuDate(), bookingRequest.getRoomCount());

		long daysCount = ChronoUnit.DAYS.between(bookingRequest.getCheckInDate(), bookingRequest.getCheckOuDate()) + 1;

		if (invetoryList.size() != daysCount) {
			throw new IllegalStateException("Room is not available anymore");
		}

		for (Invetory invetory : invetoryList) {
			invetory.setReservedCount(invetory.getReservedCount() + bookingRequest.getRoomCount());
		}

		inventoryRepository.saveAll(invetoryList);

		User user = getCurrentUser();
		// TODO :Calculate dynaimc price
		Booking booking = Booking.builder().status(BookingStatus.RESERVED).hotel(hotel).room(room)
				.checkInDate(bookingRequest.getCheckInDate()).checkOutDate(bookingRequest.getCheckOuDate()).user(user)
				.roomsCount(bookingRequest.getRoomCount()).amount(BigDecimal.TEN).build();
		booking = bookingRespository.save(booking);
		return modelMapper.map(booking, BookingDto.class);

	}

	@Override
	@Transactional
	public BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList) {
		log.info("Adding Guest for booking booking id :{}  ", bookingId);

		Booking booking = bookingRespository.findById(bookingId)
				.orElseThrow(() -> new ResourceNotFoundException("Booking not found with id :" + bookingId));

		User user  = getCurrentUser();
		if(user.equals(booking.getUser())){
			throw new UnAuthorizedException("Booking doesnot belong to this user id "+user.getId());
		}

		if (hasBookingExpired(booking)) {
			throw new IllegalStateException("Booking Expired ");
		}

		if (booking.getStatus() != BookingStatus.RESERVED) {
			throw new IllegalStateException("Booking is not under reserved state.Cannot add guest ");
		}

		for (GuestDto guestDto : guestDtoList) {
			Guest guest = modelMapper.map(guestDto, Guest.class);
			guest.setUser(getCurrentUser());
			guest = guestRepository.save(guest);
			booking.getGuests().add(guest);
		}

		booking.setStatus(BookingStatus.GUESTS_ADDED);
		booking = bookingRespository.save(booking);
		return modelMapper.map(booking, BookingDto.class);

	}

	public boolean hasBookingExpired(Booking booking) {
		return booking.getCreatedAt().plusMinutes(10).isBefore(LocalDateTime.now());
	}

	public User getCurrentUser() {
		
		return (User)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	}

	@Override
	public String initiatePayments(Long bookingId) {
		Booking booking = bookingRespository.findById(bookingId).orElseThrow(()->new ResourceNotFoundException("Booking not found with booking id"+bookingId));
		User user = getCurrentUser();
		if(user.equals(booking.getUser())){
			throw new UnAuthorizedException("Booking doesnot belong to this user id "+user.getId());
		}

		if (hasBookingExpired(booking)) {
			throw new IllegalStateException("Booking Expired ");
		}
		

	}

}
