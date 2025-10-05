package com.rohit.projects.airBNBApp.service;

import com.rohit.projects.airBNBApp.entity.Room;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteFutureInventories(Room room);
}
