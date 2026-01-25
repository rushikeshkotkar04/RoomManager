package com.example.RoomManager.controller;

import com.example.RoomManager.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/stocks")
@RequiredArgsConstructor
public class StockController {

    private final StockService service;

    @GetMapping("/day")
    public Map<String, Object> getStock(@RequestParam Long buildingId,
                                        @RequestParam String date) {
        return service.getStockForDay(buildingId, LocalDate.parse(date));
    }
}
