package com.example.RoomManager.service;

import com.example.RoomManager.dto.OrderDTO;
import com.example.RoomManager.entity.RoomPackage;
import com.example.RoomManager.repository.RoomPackageRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class OrderService {

    @Autowired
    private RoomPackageRepository roomPackageRepository;

    @Value("${spring.required.count:2}")
    private int requiredCount;

    public String sendOrder(int id){
        RoomPackage roomPackage = roomPackageRepository.getReferenceById(id);
        if (roomPackage.getCount()<requiredCount){
            OrderDTO orderDto=new OrderDTO();
            orderDto.setRoomPackageId(id);
            orderDto.setNoOfBedsheet(roomPackage.getNoOfBed());
            orderDto.setNoOfPillowCover(roomPackage.getPillowCover());
            orderDto.setNoOfTowel(roomPackage.getTowel());
            return "Order has been sent";
        }

        return "Order cannot be Sent";
    }
}
