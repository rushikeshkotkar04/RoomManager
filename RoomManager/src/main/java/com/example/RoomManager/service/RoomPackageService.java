package com.example.RoomManager.service;


import com.example.RoomManager.dto.RoomPackageDto;
import com.example.RoomManager.entity.RoomPackage;
import com.example.RoomManager.repository.RoomPackageRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class RoomPackageService {

    private final RoomPackageRepository roomPackageRepository;

    @Value("${spring.required.count:2}")
    private int requiredCount;

    public RoomPackageService(RoomPackageRepository roomPackageRepository) {
        this.roomPackageRepository = roomPackageRepository;
    }

    public List<RoomPackageDto> getAllPackagesWithStatus() {
        return roomPackageRepository.findAll().stream()
                .map(rp -> {
                    RoomPackageDto dto = new RoomPackageDto();
                    dto.setId(rp.getId());
                    dto.setRoomId(rp.getRoonId());

                    if (rp.getStoreRoom() != null) {
                        dto.setStoreId(rp.getStoreRoom().getId());
                    } else {
                        dto.setStoreId(-1);
                    }
                    dto.setNoOfBed(rp.getNoOfBed());
                    dto.setPillowCover(rp.getPillowCover());
                    dto.setTowel(rp.getTowel());
                    dto.setCount(rp.getCount());
                    dto.setLowStock(rp.getCount() < requiredCount);
                    dto.setNeeded(requiredCount - rp.getCount() > 0 ? requiredCount - rp.getCount() : 0);
                    return dto;
                })
                .toList();
    }

    public RoomPackage bookPackage(int packageId) {
        RoomPackage rp = roomPackageRepository.findById(packageId)
                .orElseThrow(() -> new RuntimeException("RoomPackage not found"));

        if (rp.getCount() <= 0) {
            throw new RuntimeException("Package out of stock");
        }

        rp.setCount(rp.getCount() - 1);
        return roomPackageRepository.save(rp);
    }

    public int getRequiredCount() {
        return requiredCount;
    }
}
