package com.rohit.projects.airBNBApp.repository;

import com.rohit.projects.airBNBApp.entity.Inventory;
import com.rohit.projects.airBNBApp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long>{

    void deleteByDateAfterAndRoom(LocalDate date, Room room);
}
