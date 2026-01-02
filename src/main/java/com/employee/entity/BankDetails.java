package com.employee.entity;
 
import java.sql.Timestamp;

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
@Table(name="sce_emp_bank_detl",schema="sce_employee")
public class BankDetails {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	@Column(name = "emp_sal_bank_detl_id")
	private int empSalBankDetlId;
	
	@Column(name = "acc_type", nullable = false)
	private String accType; // Required NOT NULL
	@Column(name = "bank_name")
	private String bankName;
	@Column(name = "bank_branch")
	private String bankBranch;
	
	@Column(name = "bank_holder_name", nullable = false)
	private String bankHolderName; // Required NOT NULL
	
	@Column(name = "acc_no", nullable = false)
	private Long accNo; // int8 in database - bigint
	
	@Column(name = "ifsc_code", nullable = false)
	private String ifscCode; // Required NOT NULL
	
	@Column(name = "net_payable")
	private Float netPayable; // Required NOT NULL - may need to set a default
	
	@Column(name = "bank_statement_cheque_path")
	private String bankStatementChequePath;
	
	private int isActive; // Default 1
	
	@ManyToOne
	@JoinColumn(name = "emp_id", nullable = false)
	private Employee empId; // Required NOT NULL
	
	@ManyToOne
	@JoinColumn(name = "emp_payment_type_id", nullable = false)
	private EmpPaymentType empPaymentTypeId; 
	
	
}
 
 