package com.example.RoomManager.controller;

import com.example.RoomManager.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class PageController {

    private final DashboardService dashboardService;

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("data", dashboardService.today(1L));
        return "dashboard";
    }

    @GetMapping("/forecast")
    public String forecast() {
        return "forecast";
    }

    @GetMapping("/bookings-page")
    public String bookings(Model model) {
        model.addAttribute("bookings",
                dashboardService.activeBookings(1L));
        return "bookings";
    }
}
