package com.example.RoomManager.controller;

import com.example.RoomManager.constants.OrderStatus;
import com.example.RoomManager.entity.StockOrder;
import com.example.RoomManager.repository.StockOrderRepository;
import com.example.RoomManager.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;
    private final StockOrderRepository repo;

    @GetMapping
    public List<StockOrder> all() {
        return repo.findAll();
    }

    @PutMapping("/{id}/receive")
    public String receive(@PathVariable Long id) {
        service.receive(id);
        return "RECEIVED";
    }
}
