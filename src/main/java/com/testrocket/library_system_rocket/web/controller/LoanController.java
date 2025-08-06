package com.testrocket.library_system_rocket.web.controller;

import com.testrocket.library_system_rocket.service.ILoanService;
import com.testrocket.library_system_rocket.web.dto.response.LoanResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private ILoanService loanService;

    @PostMapping("/borrow/{bookId}/{userId}")
    public LoanResponse borrowBook(@PathVariable Long bookId, @PathVariable Long userId) {
        return loanService.borrowBook(bookId, userId);
    }

    @PutMapping("/return/{loanId}")
    public LoanResponse returnBook(@PathVariable Long loanId, @RequestParam String returnNotes) {
        return loanService.returnBook(loanId, returnNotes);
    }

    @GetMapping("/{loanId}")
    public LoanResponse getLoanById(@PathVariable Long loanId) {
        return loanService.getById(loanId);
    }

    @GetMapping("/all")
    public List<LoanResponse> getAllLoans() {
        return loanService.getAll();
    }

    @GetMapping("/user/{userId}")
    public List<LoanResponse> getLoansByUserId(@PathVariable Long userId) {
        return loanService.getByUserId(userId);
    }

    @GetMapping("/overdue")
    public List<LoanResponse> getOverdueLoans() {
        return loanService.getOverdueLoans();
    }

    @GetMapping("/active/{userId}")
    public List<LoanResponse> getActiveLoansByUser(@PathVariable Long userId) {
        return loanService.getActiveLoansByUser(userId);
    }
}