package com.employee.dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for Basic Info Tab (Step 1)
 * Maps to: Employee, EmpDetails, EmpPfDetails entities
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BasicInfoDTO {
	
	// Employee Entity fields
	private Integer empId; // Generated after save - will be included in response
	private String firstName;
	private String lastName;
	private Date dateOfJoin;
	private Long primaryMobileNo;
	private String email;
	
	
	// Employee foreign key references (IDs) - All Integer types
	private Integer genderId;
	private Integer referenceEmpId; // Referred By
	private Integer hiredByEmpId; // Hired By
	private Integer designationId;
	private Integer departmentId;
	private Integer managerId; // Manager
	private Integer categoryId;
	private Integer reportingManagerId;
	private Integer empTypeId;
	private Integer qualificationId; // Highest Qualification
	private Integer empWorkModeId; // Working Mode
	private Integer replacedByEmpId; // Replacement Employee
	private Integer joinTypeId; // Joining As
	private Integer modeOfHiringId; // Mode of Hiring
	
	
	// EmpDetails Entity fields
	private String adhaarName;
	private Date dateOfBirth;
	
	private String aadharNum;
	private String aadharEnrolmentNum; // Aadhaar Enrollment No
	private String pancardNum;
	
	private Integer bloodGroupId;
	private Integer casteId;
	private Integer religionId;
	private Integer maritalStatusId;
	private Long sscNo; // SSC number - matches EmpDocuments.ssc_no (Long type)
	private Boolean sscNotAvailable;
	
	// EmpPfDetails Entity fields
	private String pfNo;
	private Date pfJoinDate;
	private Long preUanNum; // Previous UAN No (int8 - bigint)
	private Long uanNo; // UAN No (int8 - bigint)
	private Long preEsiNum; // Previous ESI No (int8 - bigint)
	private Long esiNo; // ESI No (int8 - bigint)
	
	// Working Information
	private Integer campusId;
	private String campusCode;
	private Integer campusTypeId; // Campus Type - might need to check BusinessType entity
	private Integer locationId; // Might be City or District
	private Integer buildingId;
	
	// Additional fields from form
	private String fatherName;
	private Integer totalExperience; // Total Years of Experience
	
	// For profile picture upload (handle separately or as base64)
	private String profilePicture; // Can be base64 string or file path
	
}

