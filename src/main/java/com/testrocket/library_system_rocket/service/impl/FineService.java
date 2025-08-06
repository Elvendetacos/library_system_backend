package com.testrocket.library_system_rocket.service.impl;

import com.testrocket.library_system_rocket.persistance.model.Fine;
import com.testrocket.library_system_rocket.persistance.model.Loan;
import com.testrocket.library_system_rocket.persistance.repository.IFineRepository;
import com.testrocket.library_system_rocket.persistance.repository.ILoanRepository;
import com.testrocket.library_system_rocket.service.IFineService;
import com.testrocket.library_system_rocket.web.dto.request.FineRequest;
import com.testrocket.library_system_rocket.web.dto.response.FineResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FineService implements IFineService {
    @Autowired
    private IFineRepository fineRepository;

    @Autowired
    private ILoanRepository loanRepository;

    @Override
    public List<FineResponse> getAll() {
        List<Fine> fines = fineRepository.findAll();
        return fines.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<FineResponse> getByUserId(Long userId) {
        List<Fine> fines = fineRepository.findByUserId(userId);
        return fines.stream()
                .map(x -> x.getFineId() == null ? null : toResponse(x))
                .collect(Collectors.toList());
    }

    @Override
    public FineResponse getByLoanId(Long loanId) {
        Fine fine = fineRepository.findByLoanId(loanId);
        return fine == null ? null : toResponse(fine);
    }

    @Override
    public FineResponse markAsPaid(Long fineId) {
        Fine fine = fineRepository.findById(fineId);
        if (fine == null) {
            return null;
        }
        fine.setStatus("PAID");
        fine.setPaymentDate(LocalDateTime.now());
        fineRepository.markAsPaid(fineId, fine.getPaymentDate());
        return toResponse(fine);
    }

    @Override
    public Double getTotalUnpaidFinesByUser(Long userId) {
        return fineRepository.getTotalUnpaidFinesByUser(userId);
    }

    @Override
    public Fine generateFineForOverdueLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId);

        if (loan == null) {
            return null;
        }

        Fine fine = new Fine();
        fine.setLoanId(loan.getLoanId());
        fine.setUserId(loan.getUserId());
        fine.setAmount(calculateFineAmount(loan));
        fine.setDescription("Multa por devolución tardía");
        fine.setStatus("PENDING");
        fine.setFineDate(LocalDate.from(LocalDateTime.now()));

        int rowsAffected = fineRepository.save(fine);

        if (rowsAffected > 0) {
            return fine;
        }

        return null;
    }

    @Override
    public void calculateOverdueFines() {

    }

    @Override
    public Fine updateFineAmount(Long fineId, Double amount) {
        return null;
    }

    private Double calculateFineAmount(Loan loan) {
        if (loan.getDueDate() == null || loan.getReturnDate() == null) {
            return 0.0;
        }

        LocalDateTime dueDate = loan.getDueDate().atStartOfDay();
        LocalDateTime returnDate = loan.getReturnDate().atStartOfDay();

        if (returnDate.isAfter(dueDate)) {
            long overdueDays = java.time.Duration.between(dueDate, returnDate).toDays();
            double finePerDay = 5.0;
            return overdueDays * finePerDay;
        }

        return 0.0;
    }

    private FineResponse toResponse(Fine fine){
        return FineResponse.builder()
                .fineId(fine.getFineId())
                .amount(fine.getAmount())
                .description(fine.getDescription())
                .status(fine.getStatus())
                .fineDate(fine.getFineDate())
                .paymentDate(fine.getPaymentDate())
                .build();
    }

    private Fine toEntity(FineRequest fineRequest){
        Fine fine = new Fine();
        fine.setLoanId(fineRequest.getLoanId());
        fine.setUserId(fineRequest.getUserId());
        fine.setAmount(fineRequest.getAmount());
        fine.setDescription(fineRequest.getDescription());
        fine.setStatus(fineRequest.getStatus());
        fine.setFineDate(fineRequest.getFineDate());
        fine.setPaymentDate(fineRequest.getPaymentDate());
        return fine;
    }
}
