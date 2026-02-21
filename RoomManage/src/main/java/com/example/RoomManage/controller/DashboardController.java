package com.example.RoomManage.controller;

import com.example.RoomManage.dao.BookingDao;
import com.example.RoomManage.dao.InventoryDao;
import com.example.RoomManage.service.PlanningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Controller
public class DashboardController {

    @Autowired
    PlanningService planning;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        Map<String,Object> plan =
                planning.planForTomorrow();

        model.addAttribute("expectedRooms",
                plan.get("expectedRooms"));
        model.addAttribute("required",
                plan.get("required"));
        model.addAttribute("shortage",
                plan.get("shortage"));

        return "dashboard";
    }
}
