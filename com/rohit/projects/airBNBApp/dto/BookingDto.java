package com.rohit.projects.airBNBApp.dto;

import com.rohit.projects.airBNBApp.entity.Hotel;
import com.rohit.projects.airBNBApp.entity.Room;
import com.rohit.projects.airBNBApp.entity.User;
import com.rohit.projects.airBNBApp.entity.enums.BookingStatus;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
public class BookingDto {
    private Long id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer roomsCount;
    private BookingStatus bookingStatus;
    private Set<GuestDto> guests;
}
