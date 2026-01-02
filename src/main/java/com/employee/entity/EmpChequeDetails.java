package com.employee.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
@Table(name = "sce_emp_cheque_details", schema = "sce_employee")
public class EmpChequeDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_cheque_details_id")
    private Integer empChequeDetailsId;

    @JsonIgnore 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "emp_id", nullable = false)
    private Employee employee; // Foreign key reference to sce_employee.sce_emp

    @Column(name = "cheque_no", nullable = false)
    private Long chequeNo;

    @Column(name = "cheque_bank_name", nullable = false, length = 50)
    private String chequeBankName;

    @Column(name = "cheque_bank_ifsc_code", nullable = false, length = 20)
    private String chequeBankIfscCode;

    @Column(name = "is_active", nullable = false)
    private Integer isActive = 1;

 
}
