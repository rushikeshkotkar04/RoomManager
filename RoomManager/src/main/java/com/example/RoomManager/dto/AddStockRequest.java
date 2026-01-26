package com.example.RoomManager.dto;

import com.example.RoomManager.constants.ProductType;
import lombok.Data;

@Data
public class AddStockRequest {
    private ProductType product;
    private int quantity;
}
