package com.example.RoomManager.entity;

import com.example.RoomManager.constants.ProductType;
import jakarta.persistence.*;
import lombok.Data;
import lombok.*;

@Entity
@Getter @Setter
public class InventoryStock {
    @Id @GeneratedValue
    private Long id;

    @Enumerated(EnumType.STRING)
    private ProductType product;

    private int availableQty;
    private int lockedQty;

    @ManyToOne
    private StoreRoom storeRoom;
}
