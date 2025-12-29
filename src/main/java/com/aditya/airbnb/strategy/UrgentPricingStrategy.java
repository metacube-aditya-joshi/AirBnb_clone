package com.aditya.airbnb.strategy;

import java.math.BigDecimal;
import java.time.LocalDate;


import com.aditya.airbnb.entity.Invetory;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class UrgentPricingStrategy implements PricingStrategy {

    private final PricingStrategy wrapped;

    @Override
    public BigDecimal calculatePrice(Invetory invetory) {
        BigDecimal price = wrapped.calculatePrice(invetory);
        LocalDate today = LocalDate.now();
        if (!invetory.getDate().isBefore(today) && invetory.getDate().isBefore(today.plusDays(7))) {
            price = price.multiply(BigDecimal.valueOf(1.7));
        }

        return price;
    }

}
