package com.example.RoomManager.controller;


import com.example.RoomManager.entity.Booking;
import com.example.RoomManager.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @PostMapping
    public ResponseEntity book(@RequestBody Booking booking){
        bookingService.bookRoom(booking);
        return ResponseEntity.ok("Booked");
    }
}
