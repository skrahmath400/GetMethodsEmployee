package com.employee.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "sce_emp_qualification", schema = "sce_employee")
public class EmpQualification {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "emp_qualification_id")
	private Integer empQualificationId;
	
	@ManyToOne
	@JoinColumn(name = "emp_id", nullable = false)
	private Employee empId;
	
	@Column(name = "institute", length = 150)
	private String institute;
	
	@Column(name = "university", length = 250)
	private String university;
	
	@ManyToOne
	@JoinColumn(name = "qualification_id", nullable = false)
	private Qualification qualificationId;
	
	@Column(name = "passedout_year")
	private Integer passedoutYear;
	
	@ManyToOne
	@JoinColumn(name = "qualification_degree_id", nullable = false)
	private QualificationDegree qualificationDegreeId;
	
	@Column(name = "specialization", length = 50)
	private String specialization;
	
	@Column(name = "is_active", nullable = false)
	private Integer isActive = 1;
	

	
}

