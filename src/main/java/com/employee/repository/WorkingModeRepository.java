package com.employee.repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.employee.dto.GenericDropdownDTO;

import com.employee.entity.WorkingMode;

public interface WorkingModeRepository extends JpaRepository<WorkingMode, Integer> {

	// Find by ID and is_active = 1
	@Query("SELECT wm FROM WorkingMode wm WHERE wm.empWorkModeId = :id AND wm.isActive = :isActive")
	Optional<WorkingMode> findByIdAndIsActive(@Param("id") Integer id, @Param("isActive") Integer isActive);

	List<WorkingMode> findByIsActive(int activeStatus);

}
