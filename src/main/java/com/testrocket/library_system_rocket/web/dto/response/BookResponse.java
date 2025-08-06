package com.testrocket.library_system_rocket.web.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Builder
@Getter @Setter
public class BookResponse {
    private Long bookId;
    private String title;
    private String author;
    private Long categoryId;
    private CategoryResponse category;
    private String description;
    private Integer totalCopies;
    private Integer availableCopies;
    private Integer pages;
    private LocalDate publicationDate;
}
