package com.aditya.airbnb.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.aditya.airbnb.entity.HotelManager;
import org.springframework.stereotype.Repository;
import com.aditya.airbnb.entity.Invetory;
import com.aditya.airbnb.entity.Room;

import jakarta.persistence.LockModeType;

@Repository
public interface InventoryRepository extends JpaRepository<Invetory, Long> {
	void deleteByDateAfterAndRoom(LocalDate date, Room room);
	@Query("""
		SELECT DISTINCT i.hotel
		FROM Inventory i
		WHERE i.city = :city
			AND i.date BETWEEN :startDate AND :endDate
			AND i.closed = false
			AND (i.totalCount - i.bookedCount - i.reservedCount) >= :roomsCount
	   GROUP BY i.hotel, i.room
	   HAVING COUNT(i.date) = :dateCount
	   """)
Page<HotelManager> findHotelsWithAvailableInventory(
		@Param("city") String city,
		@Param("startDate") LocalDate startDate,
		@Param("endDate") LocalDate endDate,
		@Param("roomsCount") Integer roomsCount,
		@Param("dateCount") Long dateCount,
		Pageable pageable
		);

	@Query("""
			SELECT i
			FROM Invetory i
			WHERE i.room.id = :roomId
			      AND i.date BETWEEN :checkInDate AND :checkoutDate
			      AND i.closed = false
			      AND (i.totalCount -i.bookedCount -i.reservedCount) >= :roomCount
			""")
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	List<Invetory> findAndLockAvailableInventory(@Param("roomId") Long roomId,
			@Param("checkInDate") LocalDate checkInDate, @Param("checkoutDate") LocalDate checkoutDate,
			@Param("roomsCount") Integer roomsCount);

	List<Invetory> findByHotelAndDateBetween(HotelManager hotel, LocalDate startDate, LocalDate endDate);

}
