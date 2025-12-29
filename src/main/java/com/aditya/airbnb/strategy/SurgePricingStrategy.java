package com.aditya.airbnb.strategy;

import java.math.BigDecimal;


import com.aditya.airbnb.entity.Invetory;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class SurgePricingStrategy implements PricingStrategy {
    private final PricingStrategy wrapped;

    @Override
    public BigDecimal calculatePrice(Invetory invetory) {
       return wrapped.calculatePrice(invetory).multiply(invetory.getSurgeFactor());
    }

}
