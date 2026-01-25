package com.example.RoomManager.controller;

import com.example.RoomManager.dto.BookRoomRequest;
import com.example.RoomManager.entity.Booking;
import com.example.RoomManager.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService service;

    @PostMapping
    public Booking book(@RequestBody BookRoomRequest request) {
        return service.book(request);
    }

    @PostMapping("/{id}/cancel")
    public String cancel(@PathVariable Long id) {
        service.cancel(id);
        return "Cancelled successfully";
    }

    @PostMapping("/bookings")
    public String bookFromUI(BookRoomRequest request) {
        service.book(request);
        return "redirect:/bookings-page";
    }

    @GetMapping("/bookings/{id}/cancel")
    public String cancelFromUI(@PathVariable Long id) {
        service.cancel(id);
        return "redirect:/bookings-page";
    }

}
