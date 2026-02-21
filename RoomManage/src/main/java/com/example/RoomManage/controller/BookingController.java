package com.example.RoomManage.controller;

import com.example.RoomManage.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BookingController {

    @Autowired
    BookingService bookingService;

    @PostMapping("/booking/confirm")
    public String confirmBooking(
            @RequestParam String packageId,
            @RequestParam int days,
            @RequestParam int rooms,
            Model model) {

        List<String> needOrder =
                bookingService.processBooking(packageId, days, rooms);

        if (!needOrder.isEmpty()) {
            model.addAttribute("products", needOrder);
            return "popup";
        }
        return "redirect:/booking";
    }
}
