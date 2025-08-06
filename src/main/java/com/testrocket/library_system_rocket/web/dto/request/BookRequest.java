package com.testrocket.library_system_rocket.web.dto.request;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Builder
@Getter @Setter
public class BookRequest {
    private String title;
    private String author;
    private Long categoryId;
    private String description;
    private Integer totalCopies;
    private Integer availableCopies;
    private Integer pages;
    private LocalDate publicationDate;
}
