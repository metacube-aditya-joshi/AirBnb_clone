package com.aditya.airbnb.strategy;

import java.math.BigDecimal;


import com.aditya.airbnb.entity.Invetory;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class OccupancyPricingStrategy implements PricingStrategy {

    private final PricingStrategy wrapped;

    @Override
    public BigDecimal calculatePrice(Invetory invetory) {
        BigDecimal price = wrapped.calculatePrice(invetory);
        double occupancyRate = (double)invetory.getBookedCount()/ invetory.getTotalCount();
        if(occupancyRate >0.8){
            price = price.multiply(BigDecimal.valueOf(1.2));
        }
        return price;
    }
}
