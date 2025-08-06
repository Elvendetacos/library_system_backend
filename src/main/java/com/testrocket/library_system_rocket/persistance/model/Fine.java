package com.testrocket.library_system_rocket.persistance.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter @Setter
public class Fine {
    private Long fineId;
    private Long loanId;
    private Long userId;
    private Double amount;
    private String description;
    private String status;
    private LocalDate fineDate;
    private LocalDateTime paymentDate;
}
