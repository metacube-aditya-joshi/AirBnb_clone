package com.aditya.airbnb.service.interfaces;

import com.aditya.airbnb.entity.Booking;

public interface CheckoutService {
    String getCheckoutSession(Booking booking, String successUrl , String failureUrl);
}
