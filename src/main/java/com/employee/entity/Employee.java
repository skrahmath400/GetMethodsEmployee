
package com.employee.entity;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "sce_emp", schema = "sce_employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_id")
    private int empId;

    private String first_name;
    private String last_name;
    private Date date_of_join;
    private long primary_mobile_no;
    private String email;
    private String user_name;
    private String password;
    private int isActive;
    private String status;

    @Transient
    private int passout_year;

    private Date contract_start_date;
    private Date contract_end_date;

    // ==== RELATIONSHIPS ====
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "gender_id")
    private Gender gender;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reference_emp_id")
    private Employee employee_reference;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hired_by_emp_id")
    private Employee employee_hired;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "designation_id")
    private Designation designation;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    private Department department;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "manager_id")
    private Employee employee_manager_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reporting_manager_id")
    private Employee employee_reporting_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emp_type_id")
    private EmployeeType employeeTypeId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "qualification_id")
    private Qualification qualification_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emp_work_mode_id")
    private WorkingMode workingMode_id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "replaced_by_emp_id", nullable = true)
    private Employee employee_replaceby_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "join_type_id")
    private JoiningAs join_type_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "qualification_id")
    private Qualification qualificationId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "mode_of_hiring_id")
    private ModeOfHiring modeOfHiring_id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emp_app_status_id")
    private EmployeeCheckListStatus empAppStatusId;

    @Column(name = "temp_payroll_id")
    private String tempPayrollId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cmps_id")
    private Campus cmpsId;

    @Column(name = "payroll_id")
    private String payrollId;

  
    @Column(name = "aagreement_type") // <-- Fix here
    private String agreementType;
    
    

}
