package com.example.RoomManager.service;

import com.example.RoomManager.entity.DailyStock;
import com.example.RoomManager.entity.Stock;
import com.example.RoomManager.repository.DailyStockRepository;
import com.example.RoomManager.repository.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockRepository stockRepo;
    private final DailyStockRepository dailyRepo;

    public Map<String, Object> getStockForDay(Long buildingId, LocalDate date) {

        List<Stock> stocks = stockRepo.findAll();
        List<DailyStock> reserved = dailyRepo.findByBuildingIdAndDate(buildingId, date);

        Map<Long, Integer> reservedMap = reserved.stream()
                .collect(Collectors.toMap(DailyStock::getItemId, DailyStock::getReservedQuantity));

        List<Map<String, Object>> response = new ArrayList<>();

        for (Stock s : stocks) {
            int used = reservedMap.getOrDefault(s.getItemId(), 0);
            int available = s.getTotalQuantity() - used;

            Map<String, Object> item = new HashMap<>();
            item.put("itemId", s.getItemId());
            item.put("total", s.getTotalQuantity());
            item.put("reserved", used);
            item.put("available", available);

            response.add(item);
        }

        return Map.of("date", date, "stocks", response);
    }
}
