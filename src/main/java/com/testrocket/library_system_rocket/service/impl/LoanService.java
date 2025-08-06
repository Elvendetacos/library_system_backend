package com.testrocket.library_system_rocket.service.impl;

import com.testrocket.library_system_rocket.persistance.model.Loan;
import com.testrocket.library_system_rocket.persistance.repository.ILoanRepository;
import com.testrocket.library_system_rocket.service.ILoanService;
import com.testrocket.library_system_rocket.service.IBookService;
import com.testrocket.library_system_rocket.service.IFineService;
import com.testrocket.library_system_rocket.web.dto.response.LoanResponse;
import com.testrocket.library_system_rocket.persistance.model.enums.LoanStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class LoanService implements ILoanService {

    @Autowired
    private ILoanRepository loanRepository;

    @Autowired
    private IBookService bookService;

    @Autowired
    private IFineService fineService;

    @Transactional
    @Override
    public LoanResponse borrowBook(Long bookId, Long userId) {
        if (!bookService.hasAvailableCopies(bookId)) {
            return null;
        }

        Double unpaidFines = fineService.getTotalUnpaidFinesByUser(userId);
        if (unpaidFines != null && unpaidFines > 0) {
            return null;
        }

        Loan loan = new Loan();
        loan.setBookId(bookId);
        loan.setUserId(userId);
        loan.setLoanDate(LocalDate.now());
        loan.setDueDate(LocalDate.now().plusDays(14));
        loan.setReturnDate(null);
        loan.setStatus(LoanStatus.ACTIVE.name());
        loan.setLoanNotes(null);
        loan.setReturnNotes(null);
        loan.setFineAmount(0.0);

        int result = loanRepository.save(loan);

        if (result > 0) {
            return toResponse(loan);
        }

        return null;
    }

    @Override
    public LoanResponse returnBook(Long loanId, String returnNotes) {
        Loan loan = loanRepository.findById(loanId);

        if (loan == null || Objects.equals(loan.getStatus(), LoanStatus.ACTIVE.name())) {
            return null;
        }

        loan.setReturnDate(LocalDate.from(LocalDateTime.now()));
        loan.setStatus(LoanStatus.RETURNED.name());
        loan.setReturnNotes(returnNotes);

        int result = loanRepository.update(loan);

        if (result > 0) {
            if (loan.getReturnDate().isAfter(loan.getDueDate())) {
                fineService.generateFineForOverdueLoan(loanId);
            }

            return toResponse(loan);
        }

        return null;
    }

    @Override
    public LoanResponse getById(Long loanId) {
        Loan loan = loanRepository.findById(loanId);
        return loan != null ? toResponse(loan) : null;
    }

    @Override
    public List<LoanResponse> getAll() {
        List<Loan> loans = loanRepository.findAll();
        return loans.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoanResponse> getByUserId(Long userId) {
        List<Loan> loans = loanRepository.findByUserId(userId);
        return loans.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoanResponse> getOverdueLoans() {
        List<Loan> loans = loanRepository.findOverdueLoans();
        return loans.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<LoanResponse> getActiveLoansByUser(Long userId) {
        List<Loan> loans = loanRepository.findByUserId(userId);
        return loans.stream()
                .filter(loan -> Objects.equals(loan.getStatus(), LoanStatus.ACTIVE.name()))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private LoanResponse toResponse(Loan loan) {
        return LoanResponse.builder()
                .loanId(loan.getLoanId())
                .bookId(loan.getBookId())
                .userId(loan.getUserId())
                .loanDate(loan.getLoanDate())
                .dueDate(loan.getDueDate())
                .returnDate(loan.getReturnDate())
                .status(loan.getStatus())
                .returnNotes(loan.getReturnNotes())
                .build();
    }
}