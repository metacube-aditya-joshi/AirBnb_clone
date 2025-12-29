package com.aditya.airbnb.strategy;

import java.math.BigDecimal;



import com.aditya.airbnb.entity.Invetory;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public class HolidayPricingStrategy implements PricingStrategy {

    private final PricingStrategy wrapped;

    

    @Override
    public BigDecimal calculatePrice(Invetory invetory) {
        BigDecimal price = wrapped.calculatePrice(invetory);
        boolean isTodayHoliday = true;
         if(isTodayHoliday){
            price = price.multiply(BigDecimal.valueOf(1.25));
         }
        return price;
    }
}
