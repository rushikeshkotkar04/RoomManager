package com.example.RoomManager.controller;

import com.example.RoomManager.entity.Apartment;
import com.example.RoomManager.service.ApartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/apartments")
@RequiredArgsConstructor
public class ApartmentController {

    private final ApartmentService service;

    @GetMapping
    public List<Apartment> get(){
        return service.getAll();
    }

    @PostMapping
    public Apartment create(@RequestParam String name) {
        return service.create(name);
    }
}
