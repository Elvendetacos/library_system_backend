package com.testrocket.library_system_rocket.service;

import com.testrocket.library_system_rocket.persistance.model.Fine;
import com.testrocket.library_system_rocket.persistance.model.Loan;
import com.testrocket.library_system_rocket.web.dto.response.FineResponse;

import java.util.List;

public interface IFineService {
    List<FineResponse> getAll();
    List<FineResponse> getByUserId(Long userId);
    FineResponse getByLoanId(Long loanId);
    FineResponse markAsPaid(Long fineId);
    Double getTotalUnpaidFinesByUser(Long userId);

    Fine generateFineForOverdueLoan(Long loanId);
    void calculateOverdueFines();
    Fine updateFineAmount(Long fineId, Double amount);
}
