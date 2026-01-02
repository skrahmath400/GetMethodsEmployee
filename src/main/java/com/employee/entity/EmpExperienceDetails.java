//package com.employee.entity;
//
//import java.sql.Date;
//import java.sql.Timestamp;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
//import jakarta.persistence.GenerationType;
//import jakarta.persistence.Id;
//import jakarta.persistence.JoinColumn;
//import jakarta.persistence.ManyToOne;
//import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//@Entity
//@Table(name="sce_emp_exp_detl",schema="sce_employee")
//public class EmpExperienceDetails {
//	@Id
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
//	@Column(name = "emp_exp_detl_id")
//	private int empExpDetlId;
//	
//	
//	@Column(name = "pre_organigation_name", nullable = false)
//	private String preOrzanigationName; // Required NOT NULL
//	
//	@Column(name = "date_of_join", nullable = false)
//	private Date dateOfJoin; // Required NOT NULL
//	
//	@Column(name = "date_of_leave", nullable = false)
//	private Date dateOfLeave; // Required NOT NULL
//	
//	@Column(name = "designation", nullable = false)
//	private String designation; // Required NOT NULL
//	
//	@Column(name = "leaving_reason", nullable = false)
//	private String leavingReason; // Required NOT NULL
//	
//	@Column(name = "nature_of_duties", nullable = false)
//	private String natureOfDuties; // Required NOT NULL
//	
//	@Column(name = "company_addr", nullable = false)
//	private String companyAddr; // Required NOT NULL
//	
//	@Column(name = "gross_salary", nullable = false)
//	private int grossSalary; // Required NOT NULL
//	@Column(name = "is_active", nullable = false)
//	private int isActive; // Default 1
//	
//	private Integer pre_chaitanya_id; // Nullable
//	
//	@ManyToOne
//	@JoinColumn(name = "emp_id", nullable = false)
//	private Employee employee; // Required NOT NULL
//
//
//}





package com.employee.entity;

import java.sql.Date;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "sce_emp_exp_detl", schema = "sce_employee")
public class EmpExperienceDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_exp_detl_id")
    private int empExpDetlId;

    @Column(name = "pre_organigation_name", nullable = false)
    private String preOrzanigationName;

    @Column(name = "date_of_join", nullable = false)
    private Date dateOfJoin;

    @Column(name = "date_of_leave", nullable = false)
    private Date dateOfLeave;

    @Column(name = "designation", nullable = false)
    private String designation;

    @Column(name = "leaving_reason", nullable = false)
    private String leavingReason;

    @Column(name = "nature_of_duties", nullable = false)
    private String natureOfDuties;

    @Column(name = "company_addr", nullable = false)
    private String companyAddr;

    @Column(name = "gross_salary", nullable = false)
    private int grossSalary;

    @Column(name = "is_active", nullable = false)
    private int isActive;

    private Integer pre_chaitanya_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emp_id", nullable = false)
    private Employee employee;
}
