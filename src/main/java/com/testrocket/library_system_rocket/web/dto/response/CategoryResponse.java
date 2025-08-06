package com.testrocket.library_system_rocket.web.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Builder
@Getter @Setter
public class CategoryResponse {
    private Long categoryId;
    private String name;
    private String description;
}
