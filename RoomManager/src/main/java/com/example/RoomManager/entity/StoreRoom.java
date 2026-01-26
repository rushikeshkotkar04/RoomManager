package com.example.RoomManager.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import lombok.*;

import java.util.*;

@Entity
@Getter @Setter
public class StoreRoom {
    @Id @GeneratedValue
    private Long id;

    @OneToOne
    private Apartment apartment;

    @OneToMany(mappedBy = "storeRoom", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<InventoryStock> stocks = new ArrayList<>();
}
