package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.employee.entity.EmpLevel;
import com.employee.dto.GenericDropdownDTO;

public interface EmpLevelRepository extends JpaRepository<EmpLevel, Integer> {

    @Query("SELECT new com.employee.dto.GenericDropdownDTO(e.empLevelId, e.empLevelName) " +
           "FROM EmpLevel e WHERE e.isActive = 1")
    List<GenericDropdownDTO> findAllActiveEmpLevels();
}

