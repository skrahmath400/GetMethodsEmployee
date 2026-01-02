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
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="sce_emp_payment_type", schema="sce_employee")
public class EmpPaymentType {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "emp_payment_type_id") // DB column name
	private int empPaymentTypeId;       // Java field name

	@Column(name = "payment_type")        // DB column name
	private String paymentType;           // Java field name
	
	@Column(name = "is_active")           // DB column name
	private Integer isActive;             // Java field name (using Integer)
	
}