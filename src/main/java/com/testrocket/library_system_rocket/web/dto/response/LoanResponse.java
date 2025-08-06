package com.testrocket.library_system_rocket.web.dto.response;

import com.testrocket.library_system_rocket.persistance.model.enums.LoanStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Date;

@Builder
@Getter @Setter
public class LoanResponse {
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

    private String bookTitle;
    private String userFullName;
}
