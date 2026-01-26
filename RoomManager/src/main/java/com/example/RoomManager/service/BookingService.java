package com.example.RoomManager.service;

import com.example.RoomManager.constants.BookingStatus;
import com.example.RoomManager.constants.ProductType;
import com.example.RoomManager.dto.CreateBookingRequest;
import com.example.RoomManager.entity.*;
import com.example.RoomManager.repository.ApartmentRepository;
import com.example.RoomManager.repository.BookingRepository;
import com.example.RoomManager.repository.InventoryRepository;
import com.example.RoomManager.repository.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepo;
    private final RoomRepository roomRepo;
    private final InventoryRepository inventoryRepo;
    private final PlanningService planningService;


    @Transactional
    public Booking create(CreateBookingRequest req) {

        try{
            Optional<Room> room = roomRepo.findById(req.getRoomId());

            System.out.println(roomRepo.findById(req.getRoomId()));
            lock(room.get());

            Booking b = new Booking();
            b.setRoom(room.get());
            b.setStartDate(req.getStartDate());
            b.setEndDate(req.getEndDate());
            b.setStatus(BookingStatus.BOOKED);
            Booking saved = bookingRepo.save(b);
            planningService.plan(b.getRoom().getApartment().getStoreRoom());


            return bookingRepo.save(b);
        }
        catch (Exception ex){
            System.out.println("Throws Exception");
        }

        return null;
    }

    @Transactional
    public Booking cancel(Long id) {
        Booking b = active(id);
        release(b.getRoom());
        b.setStatus(BookingStatus.CANCELLED);
        return bookingRepo.save(b);
    }

    @Transactional
    public Booking checkOut(Long id) {
        Booking b = active(id);
        consume(b.getRoom());
        b.setStatus(BookingStatus.CHECKED_OUT);
        return bookingRepo.save(b);
    }

    @Transactional
    public Booking checkIn(Long id) {
        Booking b = active(id);
        b.setStatus(BookingStatus.CHECKED_IN);
        return bookingRepo.save(b);
    }

    private Booking active(Long id){
        Booking b = bookingRepo.findById(id).orElseThrow();
        if(b.getStatus()==BookingStatus.CANCELLED || b.getStatus()==BookingStatus.CHECKED_OUT)
            throw new RuntimeException("Closed booking");
        return b;
    }

    private void lock(Room r){ update(r,-1,1); }
    private void release(Room r){ update(r,1,-1); }
    private void consume(Room r){ update(r,0,-1); }

    private void update(Room r,int av,int lock){
        StoreRoom s=r.getApartment().getStoreRoom();
        int beds=r.getBeds();
        move(s,ProductType.BEDSHEET,av*beds,lock*beds);
        move(s,ProductType.PILLOW_COVER,av*(beds*2),lock*(beds*2));
        move(s,ProductType.TOWEL,av*beds,lock*beds);
    }

    private void move(StoreRoom s,ProductType p,int av,int lock){
        InventoryStock st=inventoryRepo.findByStoreRoomIdAndProduct(s.getId(),p).orElseThrow();
        if(st.getAvailableQty()+av<0 || st.getLockedQty()+lock<0)
            throw new RuntimeException("Stock shortage "+p);
        st.setAvailableQty(st.getAvailableQty()+av);
        st.setLockedQty(st.getLockedQty()+lock);
    }
}
