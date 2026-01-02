package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.employee.entity.EmpChequeDetails;

@Repository
public interface EmpChequeDetailsRepository extends JpaRepository<EmpChequeDetails, Integer> {

//    @Query("SELECT c FROM EmpChequeDetails c " +
//           "WHERE c.employee.tempPayrollId = :tempPayrollId AND c.isActive = 1")
//    List<EmpChequeDetails> findByTempPayrollId(String tempPayrollId);

	List<EmpChequeDetails> findByEmployeeEmpId(int empId);
	
	@Query("SELECT e FROM EmpChequeDetails e WHERE e.employee.empId = :empId AND e.isActive = 1")
    List<EmpChequeDetails> findActiveChequesByEmpId(@Param("empId") Integer empId);
}
