package com.example.RoomManager.service;

import com.example.RoomManager.constants.ProductType;
import com.example.RoomManager.entity.Booking;
import com.example.RoomManager.entity.InventoryStock;
import com.example.RoomManager.entity.StoreRoom;
import com.example.RoomManager.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BookingEventProcessor {

    private final RequirementService requirementService;
    private final InventoryRepository inventoryRepository;
    private final OrderService orderService;

    @Async
    public void handleBookingChange(Booking booking) {

        // We plan for tomorrow (or today + 1)
        LocalDate planDate = LocalDate.now().plusDays(1);

        // If booking doesn't affect future, skip
        if (booking.getEndDate().isBefore(planDate)) {
            return;
        }

        Map<ProductType, Integer> required =
                requirementService.get(planDate).getRequired();

        StoreRoom store = booking.getRoom()
                .getApartment()
                .getStoreRoom();

        for (InventoryStock stock : store.getStocks()) {

            int needed = required.getOrDefault(stock.getProduct(), 0);
            int available = stock.getAvailableQty();

            if (available < needed) {
                int orderQty = needed - available;
                orderService.placeOrder(store, stock.getProduct(), orderQty, planDate);
            }
        }
    }
}
