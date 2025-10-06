package com.rohit.projects.airBNBApp.repository;

import com.rohit.projects.airBNBApp.entity.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}