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
@Table(name="sce_emp_app_status",schema="sce_employee")
public class EmployeeCheckListStatus{
	@Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name="emp_app_status_id")
	private int empAppStatusId;
	@Column(name="check_app_status_name")
	private String checkAppStatusName;
	private int is_active;
	
	

}
