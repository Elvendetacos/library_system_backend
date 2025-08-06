package com.testrocket.library_system_rocket.web.dto.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter @Setter
public class CategoryRequest {
    private String name;
    private String description;
}
