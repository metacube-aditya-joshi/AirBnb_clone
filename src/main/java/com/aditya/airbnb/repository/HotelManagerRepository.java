package com.aditya.airbnb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aditya.airbnb.entity.HotelManager;

@Repository
public interface HotelManagerRepository extends JpaRepository<HotelManager, Long> {

}
