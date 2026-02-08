package com.example.RoomManager.controller;

import com.example.RoomManager.dto.RoomPackageCreateRequest;
import com.example.RoomManager.entity.RoomPackage;
import com.example.RoomManager.entity.StoreRoom;
import com.example.RoomManager.repository.RoomPackageRepository;
import com.example.RoomManager.repository.StoreRoomRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/room-packages")
public class RoomPackageManageController {

    private final RoomPackageRepository roomPackageRepository;
    private final StoreRoomRepository storeRoomRepository;

    @Value("${spring.required.count:2}")
    private int defaultCount;

    public RoomPackageManageController(RoomPackageRepository roomPackageRepository,
                                       StoreRoomRepository storeRoomRepository) {
        this.roomPackageRepository = roomPackageRepository;
        this.storeRoomRepository = storeRoomRepository;
    }

    @GetMapping("/add")
    public String addRoomPackageForm(Model model) {
        model.addAttribute("roomPackage", new RoomPackageCreateRequest());
        model.addAttribute("stores", storeRoomRepository.findAll());
        return "add-room-package";
    }

    @PostMapping("/add")
    public String saveRoomPackage(
            @ModelAttribute("roomPackage") RoomPackageCreateRequest request,
            RedirectAttributes redirectAttributes
    ) {
        System.out.println("Room Package Request Controller "+ request);
        if (request.getStoreRoomId()==null){
            redirectAttributes.addFlashAttribute("msg",
                    "Store ID must be there ");
        }
        StoreRoom storeRoom = storeRoomRepository.findById(request.getStoreRoomId())
                .orElseThrow(() -> new RuntimeException("Store not found"));
        RoomPackage roomPackageById = roomPackageRepository.findByRoomIdAndStoreId(request.getRoomId(),request.getStoreRoomId());

        RoomPackage rp = new RoomPackage();
        if (roomPackageById!=null){
            rp=roomPackageById;
            System.out.println("Room Package "+rp);
            rp.setNoOfBed(rp.getNoOfBed()+request.getNoOfBed());
            rp.setPillowCover(rp.getPillowCover()+request.getPillowCover());
            rp.setTowel(rp.getTowel()+request.getTowel());
            rp.setCount(defaultCount);

            roomPackageRepository.save(rp);
        }
        else {
            rp.setRoonId(request.getRoomId());
            rp.setNoOfBed(request.getNoOfBed());
            rp.setPillowCover(request.getPillowCover());
            rp.setTowel(request.getTowel());
            rp.setStoreRoom(storeRoom);
            rp.setCount(defaultCount);

            roomPackageRepository.save(rp);
        }
        roomPackageRepository.save(rp);

        return "redirect:/packages";
    }

}
