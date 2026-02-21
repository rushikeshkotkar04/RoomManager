package com.example.RoomManage.service;

import com.example.RoomManage.dao.BookingDao;
import com.example.RoomManage.dao.InventoryDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
public class PlanningService {

    @Autowired PackageDao packageDao;
    @Autowired InventoryDao inventoryDao;
    @Autowired BookingDao bookingDao;
    @Autowired RoomDao roomDao;

    public Map<String, Object> planForTomorrow() {

        int confirmedBookings =
                bookingDao.countBookings(LocalDate.now().plusDays(1));

        int availableRooms =
                roomDao.availableRooms(LocalDate.now().plusDays(1));

        // Probability booking (business rule)
        int expectedExtra = (int)(availableRooms * 0.3);

        int expectedRooms =
                confirmedBookings + expectedExtra;

        Map<String, BigDecimal> required = new HashMap<>();

        packageDao.getPackageItems("STANDARD")
                .forEach(item -> {
                    BigDecimal total =
                            item.qtyPerDay()
                                    .multiply(BigDecimal.valueOf(expectedRooms));
                    required.put(item.productCode(), total);
                });

        Map<String, BigDecimal> shortage = new HashMap<>();

        required.forEach((product, qty) -> {
            BigDecimal available =
                    inventoryDao.available(product);
            BigDecimal safety =
                    inventoryDao.safety(product);

            if (available.subtract(safety)
                    .compareTo(qty) < 0) {
                shortage.put(product,
                        qty.subtract(available.subtract(safety)));
            }
        });

        return Map.of(
                "expectedRooms", expectedRooms,
                "required", required,
                "shortage", shortage
        );
    }
}
