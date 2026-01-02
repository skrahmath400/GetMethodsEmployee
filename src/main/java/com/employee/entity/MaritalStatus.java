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
@Table(name="sce_marital_status", schema="sce_employee")
public class MaritalStatus {
	
	
	@Id
	@Column(name="marital_status_id")
	private int maritalStatusId;
	@Column(name="marital_status_type")
	private String maritalStatusType;
	@Column(name = "is_active")
    private Integer isActive;

}
