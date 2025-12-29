package com.aditya.airbnb.strategy;

import java.math.BigDecimal;

import com.aditya.airbnb.entity.Invetory;

public interface PricingStrategy {

    BigDecimal calculatePrice(Invetory invetory);
}
