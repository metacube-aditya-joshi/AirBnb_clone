package com.aditya.airbnb.service.implementations;

import javax.management.RuntimeErrorException;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.aditya.airbnb.entity.Booking;
import com.aditya.airbnb.entity.User;
import com.aditya.airbnb.repository.BookingRespository;
import com.aditya.airbnb.service.interfaces.CheckoutService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CheckoutServiceImplementation implements CheckoutService {

    private final BookingRespository bookingRespository;

    @Override
    public String getCheckoutSession(Booking booking, String successUrl, String failureUrl) {
        User user = (User)SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        try {
            Customer customer = Customer.create(
                CustomerCreateParams.builder()
                .setEmail(user.getEmail())
                .setName(user.getName())
                .build()
                ); 

                SessionCreateParams params = SessionCreateParams.builder()
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setBillingAddressCollection(SessionCreateParams.BillingAddressCollection.REQUIRED)
                .setCustomer(customer.getId())
                .setSuccessUrl(successUrl)
                .setCancelUrl(failureUrl)
                build();

                Session session = Session.create(params);

                booking.setPayementSesssionId(session.getId());
                bookingRespository.save(booking);
                return session.getUrl();

        } catch (StripeException e) {
           throw new RuntimeException(e);
        }
        
             

    }

}
