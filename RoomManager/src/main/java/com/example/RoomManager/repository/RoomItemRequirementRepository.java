package com.example.RoomManager.repository;

import com.example.RoomManager.entity.RoomItemRequirement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomItemRequirementRepository
        extends JpaRepository<RoomItemRequirement, Long> {
}
