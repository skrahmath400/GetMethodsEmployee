package com.employee.entity;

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
@Table(name="sce_department", schema="sce_employee")
public class Department {
	
	   @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "department_id")
	    private int departmentId;

	    @Column(name = "department_name")
	    private String departmentName;

	    @Column(name = "is_active")
	    private Integer isActive;
	    
	    @ManyToOne
	    @JoinColumn(name="emp_type_id")
	    private EmployeeType empTypeId;


}
