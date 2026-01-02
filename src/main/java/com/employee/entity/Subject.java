package com.employee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="sce_subject", schema="sce_employee")
public class Subject { // Renamed from "subject"
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "subject_id") // Maps database column to Java field
	private int subjectId;       // Changed to camelCase
	
	@Column(name = "subject_name") // Maps database column to Java field
	private String subjectName;    // Changed to camelCase
	
	@Column(name = "is_active")
    private Integer isActive; 
}