package com.testrocket.library_system_rocket.service;

import com.testrocket.library_system_rocket.web.dto.response.LoanResponse;
import com.testrocket.library_system_rocket.persistance.model.enums.LoanStatus;

import java.util.List;

public interface ILoanService {
    LoanResponse borrowBook(Long bookId, Long userId);
    LoanResponse returnBook(Long loanId, String returnNotes);
    LoanResponse getById(Long loanId);
    List<LoanResponse> getAll();
    List<LoanResponse> getByUserId(Long userId);
    List<LoanResponse> getOverdueLoans();
    List<LoanResponse> getActiveLoansByUser(Long userId);
}
