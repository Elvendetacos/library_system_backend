package com.testrocket.library_system_rocket.persistance.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Getter @Setter
public class Category {
    private Long categoryId;
    private String name;
    private String description;
}
