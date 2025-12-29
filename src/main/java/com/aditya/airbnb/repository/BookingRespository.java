package com.aditya.airbnb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aditya.airbnb.entity.Booking;

public interface BookingRespository extends JpaRepository<Booking, Long> {

}
