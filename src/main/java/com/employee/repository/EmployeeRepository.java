package com.employee.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.employee.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    /**
     * Finds an active employee by their employee ID.
     * 
     * @param id the employee ID
     * @param isActive 1 for active employees, 0 for inactive
     * @return Optional containing Employee if found, else empty
     */
    @Query("SELECT e FROM Employee e WHERE e.empId = :id AND e.isActive = :isActive")
    Optional<Employee> findActiveById(@Param("id") Integer id, @Param("isActive") int isActive);

 // Finds an employee by their tempPayrollId
    Optional<Employee> findByTempPayrollId(String tempPayrollId);
    

    List<Employee> findByIsActive(int isActive);
    
    Optional<Employee> findByPayrollId(String payrollId);
//    
//    @Query("SELECT e FROM Employee e WHERE e.payrollId = :payrollId AND e.isActive = 1")
//    Employee findByPayrollId(@Param("payrollId") String payrollId);
     /**
         * --- FIX 1 ---
         * The query was using 'e.empId' and 'e.isActive'.
         * This is corrected to 'e.emp_id' and 'e.is_active' to match your entity.
         */
        @Query("SELECT e FROM Employee e WHERE e.emp_id = :id AND e.is_active = :isActive")
        Optional<Employee> findActiveById(@Param("id") Integer id, @Param("isActive") int isActive);

        /**
         * --- NO CHANGE ---
         * This method is already correct. The field 'tempPayrollId'
         * in your entity is camelCase and matches this method name.
         */
       
        /**
         * --- FIX 2 ---
         * Added @Query because the field name 'is_active' has an underscore.
         * The derived method 'findByIsActive' would fail.
         */
        @Query("SELECT e FROM Employee e WHERE e.is_active = :isActive")
        List<Employee> findByIsActive(@Param("isActive") int isActive);
        
        /**
         * --- FIX 3 ---
         * Renamed the method from 'findByPayrollId' to 'findByPayRollId'.
         * This matches the camelCase field 'payRollId' (with a capital 'R') in your entity.
         */
        Optional<Employee> findByPayRollId(String payrollId);
    }
    
    
    
    
    
    
    
}
