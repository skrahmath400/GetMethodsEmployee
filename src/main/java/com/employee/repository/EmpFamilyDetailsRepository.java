package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.employee.dto.EmpFamilyDetailsDTO;
import com.employee.entity.EmpFamilyDetails;

@Repository
public interface EmpFamilyDetailsRepository extends JpaRepository<EmpFamilyDetails, Integer> {

	 @Query("""
		        SELECT new com.employee.dto.EmpFamilyDetailsDTO(
		            e.emp_family_detl_id,
		            e.first_name,
		            e.last_name,
		            e.occupation,
		            g.genderName,
		            b.blood_group_name,
		            e.nationality,
		            r.studentRelationType,
		            e.is_dependent,
		            e.is_late,
		            e.email,
		            e.contact_no
		        )
		        FROM EmpFamilyDetails e
		        JOIN e.gender_id g
		        JOIN e.blood_group_id b
		        JOIN e.relation_id r
		        WHERE e.empId.empId = :empId
		    """)
		    List<EmpFamilyDetailsDTO> findFamilyDetailsByEmpId(int empId);
	 
	 List<EmpFamilyDetails> findByEmpId_PayrollIdAndIsActive(String payrollId, int isActive);
	 
	 List<EmpFamilyDetails> findByEmpId_EmpId(int empId);

}

