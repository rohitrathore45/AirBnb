package com.rohit.projects.airBNBApp.dto;

import com.rohit.projects.airBNBApp.entity.HotelContactInfo;
import lombok.Data;

@Data
public class HotelDto {

    private Long id;

    private String name;

    private String city;

    // stores the url of images
    private String[] photos;

    // stores the list of amenities -> Wi-Fi, and all
    private String[] amenities;

    private HotelContactInfo contactInfo;

    private Boolean active;
}
