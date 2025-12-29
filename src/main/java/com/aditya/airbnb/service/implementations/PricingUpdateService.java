package com.aditya.airbnb.service.implementations;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.aditya.airbnb.entity.HotelManager;
import com.aditya.airbnb.entity.HotelMinPrice;
import com.aditya.airbnb.entity.Invetory;
import com.aditya.airbnb.repository.HotelManagerRepository;
import com.aditya.airbnb.repository.HotelMinPriceRepositiory;
import com.aditya.airbnb.repository.InventoryRepository;
import com.aditya.airbnb.strategy.PricingService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class PricingUpdateService {
    private final HotelManagerRepository hotelManagerRepository;
    private final InventoryRepository inventoryRepository;
    private final HotelMinPriceRepositiory hotelMinPriceRepositiory;
    private final PricingService pricingService;

    @Scheduled(cron = "0 0 * * * *")
    
    public void updatePrices() {
        int page = 0;
        int batchSize = 100;

        while (true) {
            Page<HotelManager> hotelPage = hotelManagerRepository.findAll(PageRequest.of(page, batchSize));
            if (hotelPage.isEmpty()) {
                break;
            }

            hotelPage.getContent().forEach(hotel -> updateHotelPrices(hotel));

            page++;
        }
    }

    private void updateHotelPrices(HotelManager hotel) {
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = LocalDate.now().plusYears(1);

        List<Invetory> inventoryList = inventoryRepository.findByHotelAndDateBetween(hotel, startDate, endDate);
        updateInventoryPrices(inventoryList);
        updateHotelMinPrice(hotel, inventoryList, startDate, endDate);
    }

    private void updateHotelMinPrice(HotelManager hotel, List<Invetory> inventoryList, LocalDate startDate,
            LocalDate endDate) {
        Map<LocalDate, BigDecimal> dailyMinPrices = inventoryList.stream()
                .collect(Collectors.groupingBy(Invetory::getDate,
                        Collectors.mapping(Invetory::getPrice, Collectors.minBy(Comparator.naturalOrder()))))
                .entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().orElse(BigDecimal.ZERO)));

        List<HotelMinPrice> hotelMinPrices = new ArrayList();
        dailyMinPrices.forEach((date,price)->{
            HotelMinPrice hotelMinPrice = hotelMinPriceRepositiory.findByHotelAndDate(hotel,date).orElse(new HotelMinPrice(hotel,date));
            hotelMinPrice.setPrice(price);
            hotelMinPrices.add(hotelMinPrice);
        });

        hotelMinPriceRepositiory.saveAll(hotelMinPrices);
    }

    private void updateInventoryPrices(List<Invetory> invetoryList) {
        invetoryList.forEach(invetory -> {
            BigDecimal dynamicPrice = pricingService.calculateDynamicPricing(invetory);
            invetory.setPrice(dynamicPrice);
        });

        inventoryRepository.saveAll(invetoryList);
    }

}
