package com.employee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="sce_emp_level",schema="sce_employee")
public class EmpLevel {
	
	@Id
	@Column(name="emp_level_id")
	private int empLevelId;
	
	@Column(name="level_name")
	private String empLevelName;
	
	@Column(name="is_active")
	private int isActive;

}
