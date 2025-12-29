package com.aditya.airbnb.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;


import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Table
@Entity
public class Room {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne
	@JoinColumn(name = "hotel_id", nullable = false)
	private HotelManager hotel;

	@Column(nullable = false)
	private String type;

	@Column(nullable = false, precision = 10, scale = 2)
	private BigDecimal basePrice;

	// @Column(columnDefinition = "TEXT[]")
	// private String[] photos;

	// @Column(columnDefinition = "TEXT[]")
	// private String[] amenities;
	@ElementCollection
	@CollectionTable(name = "room_photos", joinColumns = @JoinColumn(name = "room_id"))
	@Column(name = "photo")
	private List<String> photos;

	@ElementCollection
	@CollectionTable(name = "room_amenities", joinColumns = @JoinColumn(name = "room_id"))
	@Column(name = "amenity")
	private List<String> amenities;

	@Column(nullable = false)
	private Integer totalCount;

	@Column(nullable = false)
	private Integer capacity;

	@CreationTimestamp
	private LocalDateTime createdAt;

	@UpdateTimestamp
	private LocalDateTime updatedAt;
}
