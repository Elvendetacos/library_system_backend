package com.testrocket.library_system_rocket.web.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

@Builder
@Getter @Setter
public class FineResponse {
    private Long fineId;
    private Long loanId;
    private Long userId;
    private Double amount;
    private String description;
    private String status;
    private LocalDate fineDate;
    private LocalDateTime paymentDate;

    private String userFullName;
    private String bookTitle;
}
