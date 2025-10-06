package com.rohit.projects.airBNBApp.service;

import com.rohit.projects.airBNBApp.dto.HotelDto;
import com.rohit.projects.airBNBApp.dto.HotelSearchRequest;
import com.rohit.projects.airBNBApp.entity.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteInventories(Room room);

    Page<HotelDto> searchHotels(HotelSearchRequest hotelSearchRequest);

}
