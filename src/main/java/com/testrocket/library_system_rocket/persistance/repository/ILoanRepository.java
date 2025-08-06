package com.testrocket.library_system_rocket.persistance.repository;

import com.testrocket.library_system_rocket.persistance.model.Loan;
import com.testrocket.library_system_rocket.persistance.model.enums.LoanStatus;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface ILoanRepository {

    @Insert("INSERT INTO LOANS(loan_id, book_id, user_id, loan_date, due_date, return_date, status, loan_notes, return_notes, fine_amount) " +
            "VALUES (seq_loan_id.NEXTVAL, #{bookId}, #{userId}, #{loanDate}, #{dueDate}, #{returnDate}, #{status}, #{loanNotes}, #{returnNotes}, #{fineAmount})")
    @SelectKey(statement = "SELECT seq_loan_id.CURRVAL FROM DUAL", keyProperty = "loanId", before = false, resultType = Long.class)
    int save(Loan loan);

    @Update("UPDATE LOANS SET return_date=#{returnDate}, status=#{status}, return_notes=#{returnNotes}, fine_amount=#{fineAmount} WHERE loan_id=#{loanId}")
    int update(Loan loan);

    @Update("UPDATE LOANS SET return_date=#{returnDate}, status='RETURNED', return_notes=#{returnNotes} WHERE loan_id=#{loanId}")
    int returnBook(@Param("loanId") Long loanId, @Param("returnDate") Date returnDate, @Param("returnNotes") String returnNotes);

    @Select("SELECT * FROM LOANS")
    List<Loan> findAll();

    @Select("SELECT * FROM LOANS WHERE loan_id = #{loanId}")
    Loan findById(@Param("loanId") Long loanId);

    @Select("SELECT * FROM LOANS WHERE user_id = #{userId}")
    List<Loan> findByUserId(@Param("userId") Long userId);

    @Select("SELECT * FROM LOANS WHERE book_id = #{bookId}")
    List<Loan> findByBookId(@Param("bookId") Long bookId);

    @Select("SELECT * FROM LOANS WHERE status = #{status}")
    List<Loan> findByStatus(@Param("status") LoanStatus status);

    @Select("SELECT * FROM LOANS WHERE due_date < SYSDATE AND status = 'ACTIVE'")
    List<Loan> findOverdueLoans();

    @Delete("DELETE FROM LOANS WHERE loan_id = #{loanId}")
    int deleteById(@Param("loanId") Long loanId);


}
