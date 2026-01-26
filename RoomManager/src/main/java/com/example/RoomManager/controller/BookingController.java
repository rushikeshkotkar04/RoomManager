package com.example.RoomManager.controller;

import com.example.RoomManager.dto.CreateBookingRequest;
import com.example.RoomManager.entity.Booking;
import com.example.RoomManager.entity.Room;
import com.example.RoomManager.repository.RoomRepository;
import com.example.RoomManager.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;
    private final RoomRepository roomRepository;

    @PostMapping
    public Booking create(@RequestBody CreateBookingRequest r){
        return service.create(r);
    }

    @PutMapping("/{id}/cancel")
    public Booking cancel(@PathVariable Long id){
        return service.cancel(id);
    }

    @PutMapping("/{id}/checkin")
    public Booking in(@PathVariable Long id){
        return service.checkIn(id);
    }

    @PutMapping("/{id}/checkout")
    public Booking out(@PathVariable Long id){
        return service.checkOut(id);
    }

    @GetMapping
    public List<Room> getAllRooms(){
        return roomRepository.findAll();
    }
}
