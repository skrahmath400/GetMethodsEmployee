package com.employee.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.employee.entity.Designation;
import com.employee.entity.QualificationDegree;

@Repository
public interface QualificationDegreeRepository extends JpaRepository<QualificationDegree, Integer> {
	List<QualificationDegree> findByQualification_QualificationIdAndIsActive(Integer qualificationId, Integer isActive);
}

