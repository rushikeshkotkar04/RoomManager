package com.example.RoomManage.service;

import com.example.RoomManage.dao.InventoryDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    PlanningService planning;
    @Autowired
    InventoryDao inventory;

    public List<String> processBooking(
            String packageId,
            int days,
            int roomsBooked) {

        List<String> needOrder = new ArrayList<>();

        var needs =
                planning.calculateDailyNeed(packageId, days, roomsBooked);

        for (var e : needs.entrySet()) {
            if (!planning.stockEnough(e.getKey(), e.getValue())) {
                needOrder.add(e.getKey());
            } else {
                inventory.deductStock(e.getKey(), e.getValue());
            }
        }
        return needOrder;
    }
}
