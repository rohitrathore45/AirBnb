package com.rohit.projects.airBNBApp.dto;

import com.rohit.projects.airBNBApp.entity.User;
import com.rohit.projects.airBNBApp.entity.enums.Gender;
import lombok.Data;

@Data
public class GuestDto {

    private Long id;
    private User use;
    private String name;
    private Gender gender;
    private Integer age;
}
