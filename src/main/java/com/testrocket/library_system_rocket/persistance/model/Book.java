package com.testrocket.library_system_rocket.persistance.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter @Setter
public class Book {
    private Long bookId;
    private String title;
    private String author;
    private Long categoryId;
    private Category category;
    private String description;
    private Integer totalCopies;
    private Integer availableCopies;
    private Integer pages;
    private LocalDate publicationDate;
}
