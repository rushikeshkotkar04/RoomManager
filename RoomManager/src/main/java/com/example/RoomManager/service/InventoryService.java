package com.example.RoomManager.service;

import com.example.RoomManager.constants.ProductType;
import com.example.RoomManager.entity.Booking;
import com.example.RoomManager.entity.InventoryStock;
import com.example.RoomManager.entity.Room;
import com.example.RoomManager.entity.StoreRoom;
import com.example.RoomManager.repository.InventoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository repo;

    public InventoryStock add(StoreRoom s, ProductType p, int q) {
        InventoryStock stock = repo.findByStoreRoomIdAndProduct(s.getId(), p)
                .orElseGet(() -> {
                    InventoryStock i = new InventoryStock();
                    i.setProduct(p);
                    i.setAvailableQty(0);
                    i.setLockedQty(0);
                    i.setStoreRoom(s);
                    return i;
                });
        stock.setAvailableQty(stock.getAvailableQty() + q);
        return repo.save(stock);
    }
}
