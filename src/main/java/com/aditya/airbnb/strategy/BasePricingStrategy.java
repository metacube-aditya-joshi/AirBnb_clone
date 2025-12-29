package com.aditya.airbnb.strategy;

import java.math.BigDecimal;



import com.aditya.airbnb.entity.Invetory;


public class BasePricingStrategy implements PricingStrategy{

    @Override
    public BigDecimal calculatePrice(Invetory invetory) {
        return invetory.getRoom().getBasePrice();    
    }

}
