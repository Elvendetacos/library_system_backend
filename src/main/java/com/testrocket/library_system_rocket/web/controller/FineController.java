package com.testrocket.library_system_rocket.web.controller;

import com.testrocket.library_system_rocket.service.IFineService;
import com.testrocket.library_system_rocket.web.dto.response.FineResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fines")
public class FineController {

    @Autowired
    private IFineService fineService;

    @GetMapping("/all")
    public List<FineResponse> getAllFines() {
        return fineService.getAll();
    }

    @GetMapping("/user/{userId}")
    public List<FineResponse> getFinesByUserId(@PathVariable Long userId) {
        return fineService.getByUserId(userId);
    }

    @GetMapping("/loan/{loanId}")
    public FineResponse getFineByLoanId(@PathVariable Long loanId) {
        return fineService.getByLoanId(loanId);
    }

    @PutMapping("/pay/{fineId}")
    public FineResponse markFineAsPaid(@PathVariable Long fineId) {
        return fineService.markAsPaid(fineId);
    }

    @GetMapping("/total-unpaid/{userId}")
    public Double getTotalUnpaidFines(@PathVariable Long userId) {
        return fineService.getTotalUnpaidFinesByUser(userId);
    }

    @PostMapping("/calculate-overdue")
    public void calculateOverdueFines() {
        fineService.calculateOverdueFines();
    }
}