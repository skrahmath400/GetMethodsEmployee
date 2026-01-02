package com.employee.repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.employee.entity.EmpPaymentType;

@Repository
public interface EmpPaymentTypeRepository extends JpaRepository<EmpPaymentType, Integer>{

	List<EmpPaymentType> findByIsActive(int activeStatus);

}
