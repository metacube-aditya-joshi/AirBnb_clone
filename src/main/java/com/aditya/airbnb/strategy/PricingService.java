package com.aditya.airbnb.strategy;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.aditya.airbnb.entity.Invetory;

@Service
public class PricingService {
    public BigDecimal calculateDynamicPricing(Invetory invetory){

        PricingStrategy pricingStrategy = new BasePricingStrategy();

        pricingStrategy = new SurgePricingStrategy(pricingStrategy);
        pricingStrategy = new OccupancyPricingStrategy(pricingStrategy);
        pricingStrategy = new UrgentPricingStrategy(pricingStrategy);
        pricingStrategy = new HolidayPricingStrategy(pricingStrategy);

        return pricingStrategy.calculatePrice(invetory);
    }
}
