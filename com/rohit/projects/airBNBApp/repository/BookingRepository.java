package com.rohit.projects.airBNBApp.repository;

import com.rohit.projects.airBNBApp.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
}
