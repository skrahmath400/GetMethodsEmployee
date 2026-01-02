package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.employee.dto.GenericDropdownDTO;
import com.employee.entity.OrgBank;

public interface OrgBankRepository extends JpaRepository<OrgBank, Integer> {

	 List<OrgBank> findByIsActive(Integer isActive);
}
