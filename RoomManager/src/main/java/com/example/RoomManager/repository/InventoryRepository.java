package com.example.RoomManager.repository;

import com.example.RoomManager.constants.ProductType;
import com.example.RoomManager.entity.InventoryStock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InventoryRepository extends JpaRepository<InventoryStock,Long>{
    Optional<InventoryStock> findByStoreRoomIdAndProduct(Long id, ProductType p);
}
