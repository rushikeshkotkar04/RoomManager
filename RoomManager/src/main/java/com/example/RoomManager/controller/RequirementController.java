package com.example.RoomManager.controller;

import com.example.RoomManager.dto.RequirementResponse;
import com.example.RoomManager.service.RequirementService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/requirements")
public class RequirementController {

    private final RequirementService service;
    private final RequirementService requirementService;

    @GetMapping
    public RequirementResponse byDate(@RequestParam LocalDate date) {
        return requirementService.get(date);
    }

    @GetMapping("/tomorrow")
    public RequirementResponse tomorrow() {
        return requirementService.get(LocalDate.now().plusDays(1));
    }


}
