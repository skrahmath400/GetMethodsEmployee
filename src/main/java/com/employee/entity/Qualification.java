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
@Table(name="sce_qualification", schema="sce_employee")
public class Qualification {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "qualification_id") // Database column is unchanged
	private int qualificationId; // Java field is changed
	
	@Column(name = "qualification_name") // Database column is unchanged
	private String qualificationName; // Java field is changed
	
	@Column(name = "is_active")
    private Integer isActive; // This one was already correct

}