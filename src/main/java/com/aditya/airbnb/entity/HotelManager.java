package com.aditya.airbnb.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "hotels")
public class HotelManager {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String name;

	private String city;

	// @Column(columnDefinition = "TEXT[]")
	// private String[] photos;

	// @Column(columnDefinition = "TEXT[]")
	// private String[] amenities;

	@ElementCollection
	@CollectionTable(name = "hotel_photos", joinColumns = @JoinColumn(name = "hotel_id"))
	@Column(name = "photo")
	private List<String> photos;

	@ElementCollection
	@CollectionTable(name = "hotel_amenities", joinColumns = @JoinColumn(name = "hotel_id"))
	@Column(name = "amenity")
	private List<String> amenities;

	@CreationTimestamp
	private LocalDateTime createdAt;

	@UpdateTimestamp
	private LocalDateTime updatedAt;

	@Embedded
	private HotelContactInfo contactInfo;

	@Column(nullable = false)
	private Boolean active;

	@ManyToOne(optional = false)
	private User owner;
	@JsonIgnore
	@OneToMany(mappedBy = "hotel")
	private List<Room> rooms;
}
