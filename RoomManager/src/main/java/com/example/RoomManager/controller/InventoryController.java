package com.example.RoomManager.controller;

import com.example.RoomManager.dto.AddStockRequest;
import com.example.RoomManager.entity.Apartment;
import com.example.RoomManager.entity.InventoryStock;
import com.example.RoomManager.repository.ApartmentRepository;
import com.example.RoomManager.repository.InventoryRepository;
import com.example.RoomManager.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final ApartmentRepository aptRepo;
    private final InventoryService service;
    private final InventoryRepository inventoryRepo;

    @GetMapping
    public List<InventoryStock> all() {
        return inventoryRepo.findAll();
    }


    @PostMapping("/{apartmentId}")
    public InventoryStock add(@PathVariable Long apartmentId,
                              @RequestBody AddStockRequest r) {

        Apartment a = aptRepo.findById(apartmentId).orElseThrow();
        return service.add(a.getStoreRoom(), r.getProduct(), r.getQuantity());
    }
}
