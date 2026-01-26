package com.example.RoomManager;

import com.example.RoomManager.constants.ProductType;
import com.example.RoomManager.entity.Apartment;
import com.example.RoomManager.entity.InventoryStock;
import com.example.RoomManager.entity.Room;
import com.example.RoomManager.entity.StoreRoom;
import com.example.RoomManager.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class RoomManagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(RoomManagerApplication.class, args);
	}

	@Bean
	CommandLineRunner bootstrap(
			ApartmentRepository apartmentRepo,
			StoreRoomRepository storeRoomRepo,
			RoomRepository roomRepo,
			InventoryRepository inventoryRepo) {

		return args -> {

			Apartment apt = apartmentRepo.findAll()
					.stream()
					.findFirst()
					.orElseGet(() -> {
						Apartment a = new Apartment();
						a.setName("Default Apartment");
						return apartmentRepo.save(a);
					});

			List<Apartment> apartments=apartmentRepo.findAll();
			System.out.println("Apartment--> "+apartments.get(0).getId());

			StoreRoom store = storeRoomRepo.findByApartmentId(apt.getId())
					.orElseGet(() -> {
						StoreRoom s = new StoreRoom();
						s.setApartment(apt);
						return storeRoomRepo.save(s);
					});

			apt.setStoreRoom(store);
			apartmentRepo.save(apt);

			if (roomRepo.findByApartmentId(apt.getId()).isEmpty()) {

				Room r1 = new Room();
				r1.setRoomNumber("101");
				r1.setBeds(2);
				r1.setApartment(apt);

				Room r2 = new Room();
				r2.setRoomNumber("102");
				r2.setBeds(3);
				r2.setApartment(apt);

				System.out.println("Rooms added");

				roomRepo.saveAll(List.of(r1, r2));
			}

			for (ProductType p : ProductType.values()) {

				inventoryRepo.findByStoreRoomIdAndProduct(store.getId(), p)
						.orElseGet(() -> {

							InventoryStock st = new InventoryStock();
							st.setProduct(p);
							st.setAvailableQty(100);
							st.setLockedQty(0);
							st.setStoreRoom(store);

							return inventoryRepo.save(st);
						});
			}

			System.out.println("✔ RoomManager fully initialized");
		};
	}
}
