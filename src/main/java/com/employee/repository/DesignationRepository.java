package com.employee.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.employee.entity.Designation;

@Repository
public interface DesignationRepository extends JpaRepository<Designation, Integer> {

	// FIX 1: Changed "d.designation_id" to the Java field name "d.designationId"
	@Query("SELECT d FROM Designation d WHERE d.designationId = :id AND d.isActive = :isActive")
	Optional<Designation> findByIdAndIsActive(@Param("id") Integer id, @Param("isActive") Integer isActive);

	// FIX 2: Changed method name from "findByDepartmentType..." to "findByDepartment_DepartmentId..."
	// This correctly traverses Designation -> Department -> departmentId
	List<Designation> findByDepartmentId_DepartmentIdAndIsActive(int departmentId, int isActive);

}