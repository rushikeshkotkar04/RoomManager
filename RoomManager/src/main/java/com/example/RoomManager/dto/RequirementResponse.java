package com.example.RoomManager.dto;

import com.example.RoomManager.constants.ProductType;
import lombok.AllArgsConstructor;
import lombok.*;

import java.time.LocalDate;
import java.util.Map;

@Getter @AllArgsConstructor
public class RequirementResponse {
    private LocalDate date;
    private Map<ProductType,Integer> required;
}
