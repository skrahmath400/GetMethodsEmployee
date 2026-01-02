package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.employee.entity.EmpExperienceDetails;

@Repository
public interface EmpExperienceDetailsRepository extends JpaRepository<EmpExperienceDetails, Integer> {


	@Query("SELECT e FROM EmpExperienceDetails e JOIN e.employee emp WHERE emp.tempPayrollId = :tempPayrollId")
	List<EmpExperienceDetails> findExperienceByTempPayrollId(@Param("tempPayrollId") String tempPayrollId);
	
	@Query("SELECT e FROM EmpExperienceDetails e WHERE e.employee.empId = :empId AND e.isActive = 1")
    List<EmpExperienceDetails> findActiveByEmployeeId(@Param("empId") int empId);

}
