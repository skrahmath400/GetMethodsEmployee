package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.employee.entity.BankDetails;

@Repository
public interface BankDetailsRepository extends JpaRepository<BankDetails, Integer> {

    @Query("SELECT b FROM BankDetails b " +
           "JOIN FETCH b.empPaymentTypeId pt " +
           "WHERE b.empId.empId = :empId AND b.isActive = 1")
    List<BankDetails> findActiveBankDetailsByEmpId(@Param("empId") int empId);

    @Query("SELECT b FROM BankDetails b WHERE b.empId.payrollId = :payrollId")
    List<BankDetails> findByEmployeePayrollId(String payrollId);

    List<BankDetails> findByEmpId_EmpId(int empId);
}
