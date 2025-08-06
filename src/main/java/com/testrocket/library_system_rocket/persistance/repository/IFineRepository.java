package com.testrocket.library_system_rocket.persistance.repository;

import com.testrocket.library_system_rocket.persistance.model.Fine;
import org.apache.ibatis.annotations.*;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Repository
public interface IFineRepository {

    @Insert("INSERT INTO fines(fine_id, loan_id, user_id, amount, description, status, fine_date, payment_date) " +
            "VALUES (seq_fine_id.NEXTVAL, #{loanId}, #{userId}, #{amount}, #{description}, #{status}, #{fineDate}, #{paymentDate})")
    @SelectKey(statement = "SELECT seq_fine_id.CURRVAL FROM DUAL", keyProperty = "fineId", before = false, resultType = Long.class)
    int save(Fine fine);

    @Update("UPDATE FINES SET amount=#{amount}, description=#{description}, status=#{status}, payment_date=#{paymentDate} WHERE fine_id=#{fineId}")
    int update(Fine fine);

    @Update("UPDATE FINES SET status='PAID', payment_date=#{paymentDate} WHERE fine_id=#{fineId}")
    int markAsPaid(@Param("fineId") Long fineId, @Param("paymentDate") LocalDateTime paymentDate);

    @Select("SELECT * FROM FINES")
    List<Fine> findAll();

    @Select("SELECT * FROM FINES WHERE fine_id = #{fineId}")
    Fine findById(@Param("fineId") Long fineId);

    @Select("SELECT * FROM FINES WHERE user_id = #{userId}")
    List<Fine> findByUserId(@Param("userId") Long userId);

    @Select("SELECT * FROM FINES WHERE loan_id = #{loanId}")
    Fine findByLoanId(@Param("loanId") Long loanId);

    @Select("SELECT * FROM FINES WHERE status = #{status}")
    List<Fine> findByStatus(@Param("status") String status);

    @Select("SELECT SUM(amount) FROM FINES WHERE user_id = #{userId} AND status = 'PENDING'")
    Double getTotalUnpaidFinesByUser(@Param("userId") Long userId);

    @Delete("DELETE FROM FINES WHERE fine_id = #{fineId}")
    int deleteById(@Param("fineId") Long fineId);
}
