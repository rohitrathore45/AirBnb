package com.rohit.projects.airBNBApp.service;

import com.rohit.projects.airBNBApp.dto.BookingDto;
import com.rohit.projects.airBNBApp.dto.BookingRequest;
import com.rohit.projects.airBNBApp.dto.GuestDto;

import java.util.List;

public interface BookingService {


    BookingDto initialiseBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);
}
