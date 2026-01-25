package com.example.RoomManager.service;

import com.example.RoomManager.entity.Booking;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService service;

    // 1️⃣ Today's requirement
    @GetMapping("/today")
    public Map<String, Object> today(@RequestParam Long buildingId) {
        return service.today(buildingId);
    }

    // 2️⃣ Particular date
    @GetMapping("/date")
    public Map<String, Object> byDate(@RequestParam Long buildingId,
                                      @RequestParam String date) {
        return service.byDate(buildingId, LocalDate.parse(date));
    }

    // 3️⃣ Date range forecast
    @GetMapping("/range")
    public List<Map<String, Object>> range(@RequestParam Long buildingId,
                                           @RequestParam String from,
                                           @RequestParam String to) {
        return service.range(
                buildingId,
                LocalDate.parse(from),
                LocalDate.parse(to)
        );
    }

    // 4️⃣ Active bookings
    @GetMapping("/bookings")
    public List<Booking> activeBookings(@RequestParam Long buildingId) {
        return service.activeBookings(buildingId);
    }
}
