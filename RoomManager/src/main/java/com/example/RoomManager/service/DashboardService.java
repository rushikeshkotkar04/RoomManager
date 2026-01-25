package com.example.RoomManager.service;

import com.example.RoomManager.entity.Booking;
import com.example.RoomManager.entity.DailyStock;
import com.example.RoomManager.entity.Stock;
import com.example.RoomManager.repository.BookingRepository;
import com.example.RoomManager.repository.DailyStockRepository;
import com.example.RoomManager.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final DailyStockRepository dailyRepo;
    private final StockRepository stockRepo;
    private final BookingRepository bookingRepo;

    public Map<String, Object> today(Long buildingId) {
        return byDate(buildingId, LocalDate.now());
    }

    public Map<String, Object> byDate(Long buildingId, LocalDate date) {

        List<DailyStock> dailyStocks =
                dailyRepo.findByBuildingIdAndDate(buildingId, date);

        List<Stock> totalStocks =
                stockRepo.findAll();

        Map<Long, Integer> reservedMap = dailyStocks.stream()
                .collect(Collectors.toMap(
                        DailyStock::getItemId,
                        DailyStock::getReservedQuantity
                ));

        List<Map<String, Object>> result = new ArrayList<>();

        for (Stock s : totalStocks) {
            if (!s.getBuildingId().equals(buildingId)) continue;

            int reserved = reservedMap.getOrDefault(s.getItemId(), 0);
            int available = s.getTotalQuantity() - reserved;

            Map<String, Object> item = new LinkedHashMap<>();
            item.put("itemId", s.getItemId());
            item.put("totalStock", s.getTotalQuantity());
            item.put("requiredToday", reserved);
            item.put("available", available);

            result.add(item);
        }

        return Map.of(
                "date", date,
                "buildingId", buildingId,
                "items", result
        );
    }

    public List<Map<String, Object>> range(Long buildingId, LocalDate from, LocalDate to) {

        List<Map<String, Object>> response = new ArrayList<>();

        for (LocalDate date = from; !date.isAfter(to); date = date.plusDays(1)) {
            response.add(byDate(buildingId, date));
        }
        return response;
    }

    public List<Booking> activeBookings(Long buildingId) {

        LocalDate today = LocalDate.now();

        return bookingRepo.findAll().stream()
                .filter(b -> b.getBuildingId().equals(buildingId))
                .filter(b -> b.getStatus() == Booking.Status.BOOKED)
                .filter(b -> !b.getEndDate().isBefore(today))
                .toList();
    }
}

