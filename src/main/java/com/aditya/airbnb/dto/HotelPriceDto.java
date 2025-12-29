package com.aditya.airbnb.dto;

import com.aditya.airbnb.entity.HotelManager;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class HotelPriceDto {
    HotelManager hotel;
    Double price;
}
