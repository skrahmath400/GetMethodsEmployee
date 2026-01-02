package com.employee.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="sce_emp_costcenter",schema="sce_employee")
public class CostCenter {
	
	
	@Id
	@Column(name="cost_center_id")
	private int costCenterId;
	
	@Column(name="cost_center_name")
	private String costCenterName;
	
	@Column(name="cost_center_code")
	private int costCenterCode;
	
//	@Column(name="is_active")
//	private int isActive;

}
