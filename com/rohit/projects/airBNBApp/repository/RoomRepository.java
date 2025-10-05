package com.rohit.projects.airBNBApp.repository;

import com.rohit.projects.airBNBApp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
}
