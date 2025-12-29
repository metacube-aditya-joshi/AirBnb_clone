package com.aditya.airbnb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aditya.airbnb.entity.Guest;

public interface GuestRepository extends JpaRepository<Guest, Long> {

}
