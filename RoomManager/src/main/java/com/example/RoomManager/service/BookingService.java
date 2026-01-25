package com.example.RoomManager.service;

import com.example.RoomManager.dto.BookRoomRequest;
import com.example.RoomManager.entity.Booking;
import com.example.RoomManager.entity.DailyStock;
import com.example.RoomManager.entity.RoomItemRequirement;
import com.example.RoomManager.entity.Stock;
import com.example.RoomManager.repository.BookingRepository;
import com.example.RoomManager.repository.DailyStockRepository;
import com.example.RoomManager.repository.RoomItemRequirementRepository;
import com.example.RoomManager.repository.StockRepository;
import jakarta.transaction.Transactional;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Data
@Service
@RequiredArgsConstructor
public class BookingService {

    private final StockRepository stockRepo;
    private final DailyStockRepository dailyRepo;
    private final BookingRepository bookingRepo;
    private final RoomItemRequirementRepository reqRepo;

    @Transactional
    public Booking book(BookRoomRequest req) {

        List<RoomItemRequirement> requirements = reqRepo.findAll();

        for (LocalDate date = req.startDate; !date.isAfter(req.endDate); date = date.plusDays(1)) {

            for (RoomItemRequirement r : requirements) {

                Stock stock = stockRepo.findByBuildingIdAndItemId(req.buildingId, r.getItemId())
                        .orElseThrow();

                LocalDate finalDate = date;
                DailyStock daily = dailyRepo
                        .lockStock(req.buildingId, r.getItemId(), date)
                        .orElseGet(() -> {
                            DailyStock d = new DailyStock();
                            d.setBuildingId(req.buildingId);
                            d.setItemId(r.getItemId());
                            d.setDate(finalDate);
                            d.setReservedQuantity(0);
                            return d;
                        });

                int available = stock.getTotalQuantity() - daily.getReservedQuantity();

                if (available < r.getQuantityPerRoom()) {
                    throw new RuntimeException("Not enough stock on " + date);
                }

                daily.setReservedQuantity(daily.getReservedQuantity() + r.getQuantityPerRoom());
                dailyRepo.save(daily);
            }
        }

        Booking booking = new Booking();
        booking.setRoomId(req.roomId);
        booking.setBuildingId(req.buildingId);
        booking.setStartDate(req.startDate);
        booking.setEndDate(req.endDate);
        booking.setStatus(Booking.Status.BOOKED);

        return bookingRepo.save(booking);
    }

    @Transactional
    public void cancel(Long bookingId) {

        Booking booking = bookingRepo.findById(bookingId).orElseThrow();

        if (booking.getStatus() == Booking.Status.CANCELLED) return;

        List<RoomItemRequirement> requirements = reqRepo.findAll();

        for (LocalDate date = booking.getStartDate();
             !date.isAfter(booking.getEndDate());
             date = date.plusDays(1)) {

            for (RoomItemRequirement r : requirements) {

                DailyStock daily = dailyRepo
                        .lockStock(booking.getBuildingId(), r.getItemId(), date)
                        .orElseThrow();

                daily.setReservedQuantity(
                        daily.getReservedQuantity() - r.getQuantityPerRoom()
                );
            }
        }

        booking.setStatus(Booking.Status.CANCELLED);
    }
}
