package com.example.RoomManager.controller;

import com.example.RoomManager.entity.StoreRoom;
import com.example.RoomManager.repository.StoreRoomRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/stores")
public class StoreRoomController {

    private final StoreRoomRepository storeRoomRepository;

    public StoreRoomController(StoreRoomRepository storeRoomRepository) {
        this.storeRoomRepository = storeRoomRepository;
    }

    // List stores
    @GetMapping
    public String listStores(Model model) {
        model.addAttribute("stores", storeRoomRepository.findAll());
        return "stores";
    }

    // Show add store page
    @GetMapping("/add")
    public String addStoreForm(Model model) {
        model.addAttribute("store", new StoreRoom());
        return "add-store";
    }

    // Save store
    @PostMapping("/add")
    public String saveStore(@ModelAttribute StoreRoom store) {
        storeRoomRepository.save(store);
        return "redirect:/stores";
    }
}
