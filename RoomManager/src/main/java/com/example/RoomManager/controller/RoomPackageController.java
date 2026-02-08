package com.example.RoomManager.controller;

import com.example.RoomManager.dto.RoomPackageDto;
import com.example.RoomManager.entity.RoomPackage;
import com.example.RoomManager.service.OrderService;
import com.example.RoomManager.service.RoomPackageService;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;


@Controller
@RequestMapping("/packages")
public class RoomPackageController {

    private final RoomPackageService service;
    private final OrderService orderService;

    public RoomPackageController(RoomPackageService service, OrderService orderService) {
        this.service = service;
        this.orderService = orderService;
    }

    @GetMapping
    public String showPackages(Model model) {
        List<RoomPackageDto> packages = service.getAllPackagesWithStatus();
        model.addAttribute("packages", packages);
        return "packages";
    }

    @PostMapping("/book")
    public String bookPackage(@RequestParam int packageId, RedirectAttributes redirectAttributes) {
        try {
            RoomPackage booked = service.bookPackage(packageId);
            redirectAttributes.addFlashAttribute("success",
                    "Package booked. New count: " + booked.getCount());
        } catch (RuntimeException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/packages";
    }

    @PostMapping("/order/{id}")
    public String orderPacakge(@PathVariable int id,RedirectAttributes redirectAttributes) {
//        model.addAttribute("order message","Order sent successfully");
        String result = orderService.sendOrder(id);
        redirectAttributes.addFlashAttribute("orderMessage", result+" "+id);
        return "redirect:/packages";
    }
}
