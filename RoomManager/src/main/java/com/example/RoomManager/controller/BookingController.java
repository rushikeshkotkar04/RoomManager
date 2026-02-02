package com.example.RoomManager.controller;


import com.example.RoomManager.entity.Booking;
import com.example.RoomManager.service.BookingService;
import com.example.RoomManager.service.PlanningService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final PlanningService planningService;

    @PostMapping
    public ResponseEntity book(@RequestBody Booking booking){
        bookingService.bookRoom(booking);
        return ResponseEntity.ok("Booked");
    }

    @GetMapping
    public ResponseEntity booking(@RequestBody Booking booking){
        planningService.planForRooms(booking);
        return ResponseEntity.ok("Ok");
    }
}
