package com.testrocket.library_system_rocket.persistance.model;

import com.testrocket.library_system_rocket.persistance.model.enums.LoanStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Getter @Setter
public class Loan {
    private Long loanId;
    private Long bookId;
    private Long userId;
    private LocalDate loanDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private String status;
    private String loanNotes;
    private String returnNotes;
    private Double fineAmount;
}
