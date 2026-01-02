package com.employee.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.employee.entity.EmpQualification;
import com.employee.entity.Employee;

@Repository
public interface EmpQualificationRepository extends JpaRepository<EmpQualification, Integer> {
	
	@Query("SELECT eq FROM EmpQualification eq JOIN FETCH eq.qualificationId q WHERE eq.empId = :employee AND eq.isActive = 1")
    List<EmpQualification> findActiveQualificationsByEmployee(Optional<Employee> employee);

    /**
     * Finds a specific active qualification for an employee by the qualification's name (e.g., "Bachelors").
     * This uses Spring Data JPA's property traversal.
     */
	 @Query("SELECT eq FROM EmpQualification eq " +
	           "WHERE eq.empId.payrollId = :payrollId AND eq.isActive = 1")
	    List<EmpQualification> findByEmployeePayrollId(@Param("payrollId") String payrollId);

}

