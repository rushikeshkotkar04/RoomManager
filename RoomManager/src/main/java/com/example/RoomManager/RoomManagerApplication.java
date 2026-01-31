package com.example.RoomManager;

import com.example.RoomManager.constants.RoomStatus;
import com.example.RoomManager.entity.Apartment;
import com.example.RoomManager.entity.Room;
import com.example.RoomManager.entity.StoreRoom;
import com.example.RoomManager.repository.ApartmentRepo;
import com.example.RoomManager.repository.RoomRepo;
import com.example.RoomManager.repository.StoreRoomRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class RoomManagerApplication {

    public static void main(String[] args) {
		SpringApplication.run(RoomManagerApplication.class, args);
	}

}
