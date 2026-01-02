//package com.employee.service;
//
//import org.modelmapper.ModelMapper;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.employee.dto.AddressInfoDTO;
//import com.employee.dto.BankInfoDTO;
//import com.employee.dto.BasicInfoDTO;
//import com.employee.dto.CategoryInfoDTO;
//import com.employee.dto.DocumentDTO;
//import com.employee.dto.EmployeeOnboardingDTO;
//import com.employee.dto.FamilyInfoDTO;
//import com.employee.dto.PreviousEmployerInfoDTO;
//import com.employee.dto.QualificationDTO;
//import com.employee.entity.BankDetails;
//import com.employee.entity.EmpaddressInfo;
//import com.employee.entity.EmpDetails;
//import com.employee.entity.EmpDocuments;
//import com.employee.entity.EmpExperienceDetails;
//import com.employee.entity.EmpFamilyDetails;
//import com.employee.entity.EmpPfDetails;
//import com.employee.entity.EmpQualification;
//import com.employee.entity.Employee;
//import com.employee.exception.ResourceNotFoundException;
//import com.employee.repository.BloodGroupRepository;
//import com.employee.repository.CasteRepository;
//import com.employee.repository.CategoryRepository;
//import com.employee.repository.CityRepository;
//import com.employee.repository.CountryRepository;
//import com.employee.repository.DepartmentRepository;
//import com.employee.repository.DesignationRepository;
//import com.employee.repository.DistrictRepository;
//import com.employee.repository.EmpaddressInfoRepository;
//import com.employee.repository.EmpDetailsRepository;
//import com.employee.repository.EmpDocTypeRepository;
//import com.employee.repository.EmpDocumentsRepository;
//import com.employee.repository.EmpExperienceDetailsRepository;
//import com.employee.repository.EmpFamilyDetailsRepository;
//import com.employee.repository.EmpPfDetailsRepository;
//import com.employee.repository.EmpQualificationRepository;
//import com.employee.repository.EmpSubjectRepository;
//import com.employee.repository.EmployeeCheckListStatusRepository;
//import com.employee.repository.EmployeeRepository;
//import com.employee.repository.EmployeeTypeRepository;
//import com.employee.repository.GenderRepository;
//import com.employee.repository.JoiningAsRepository;
//import com.employee.repository.MaritalStatusRepository;
//import com.employee.repository.ModeOfHiringRepository;
//import com.employee.repository.QualificationDegreeRepository;
//import com.employee.repository.QualificationRepository;
//import com.employee.repository.RelationRepository;
//import com.employee.repository.RelegionRepository;
//import com.employee.repository.StateRepository;
//import com.employee.repository.WorkingModeRepository;
//import com.employee.repository.BankDetailsRepository;
//
//import com.employee.repository.SubjectRepository;
////import com.employee.entity.EmpSubject;
////import com.employee.entity.Subject;
//
//@Service
//@Transactional
//public class EmployeeService {
//
//	private static final Logger logger = LoggerFactory.getLogger(EmployeeService.class);
//
//	@Autowired
//	private EmployeeRepository employeeRepository;
//
//	@Autowired
//	private EmpDetailsRepository empDetailsRepository;
//
//	@Autowired
//	private EmpPfDetailsRepository empPfDetailsRepository;
//
//	@Autowired
//	private EmpaddressInfoRepository empaddressInfoRepository;
//
//	@Autowired
//	private EmpFamilyDetailsRepository empFamilyDetailsRepository;
//
//	@Autowired
//	private EmpExperienceDetailsRepository empExperienceDetailsRepository;
//
//	@Autowired
//	private EmpQualificationRepository empQualificationRepository;
//
//	@Autowired
//	private EmpDocumentsRepository empDocumentsRepository;
//
//	@Autowired
//	private BankDetailsRepository bankDetailsRepository;
//	
//	@Autowired
//	private DepartmentRepository departmentRepository;
//
//	// Master Data Repositories
//	@Autowired
//	private GenderRepository genderRepository;
//
//	@Autowired
//	private BloodGroupRepository bloodGroupRepository;
//
//	@Autowired
//	private CasteRepository casteRepository;
//
//	@Autowired
//	private RelegionRepository relegionRepository;
//
//	@Autowired
//	private CategoryRepository categoryRepository;
//
//	@Autowired
//	private DesignationRepository designationRepository;
//
//	@Autowired
//	private EmployeeTypeRepository employeeTypeRepository;
//
//	@Autowired
//	private QualificationRepository qualificationRepository;
//
//	@Autowired
//	private QualificationDegreeRepository qualificationDegreeRepository;
//
//	@Autowired
//	private WorkingModeRepository workingModeRepository;
//
//	@Autowired
//	private JoiningAsRepository joiningAsRepository;
//
//	@Autowired
//	private ModeOfHiringRepository modeOfHiringRepository;
//
//	@Autowired
//	private EmployeeCheckListStatusRepository employeeCheckListStatusRepository;
//
//	@Autowired
//	private MaritalStatusRepository maritalStatusRepository;
//
//	@Autowired
//	private CountryRepository countryRepository;
//
//	@Autowired
//	private StateRepository stateRepository;
//
//	@Autowired
//	private CityRepository cityRepository;
//
//	@Autowired
//	private DistrictRepository districtRepository;
//
//	@Autowired
//	private RelationRepository relationRepository;
//
//	@Autowired
//	private EmpDocTypeRepository empDocTypeRepository;
//
//	@Autowired
//	private EmpSubjectRepository empSubjectRepository;
//	
//	@Autowired
//	private SubjectRepository subjectRepository;
//
//	@Autowired
//	private ModelMapper modelMapper;
//
//	/**
//	 * Main method to onboard employee - handles all 8 tabs in ONE POST request
//	 * @param onboardingDTO Contains all data from all 8 tabs
//	 * @return Same DTO structure that was posted, with emp_id added
//	 */
//	public EmployeeOnboardingDTO onboardEmployee(EmployeeOnboardingDTO onboardingDTO) {
//		
//		// Step 1: Save Basic Info (Tab 1) - Employee, EmpDetails, EmpPfDetails
//		Employee employee = saveBasicInfo(onboardingDTO.getBasicInfo());
//		
//		// Step 2: Save Address Info (Tab 2) - Two address records
//		saveAddressInfo(onboardingDTO.getAddressInfo(), employee);
//		
//		// Step 3: Save Family Info (Tab 3) - Multiple family member records
//		saveFamilyInfo(onboardingDTO.getFamilyInfo(), employee);
//		
//		// Step 4: Save Previous Employer Info (Tab 4) - Multiple experience records
//		savePreviousEmployerInfo(onboardingDTO.getPreviousEmployerInfo(), employee);
//		
//		// Step 5: Save Qualification (Tab 5) - Multiple qualification records
//		saveQualifications(onboardingDTO.getQualification(), employee);
//		
//		// Step 6: Save Documents (Tab 6) - Multiple document records
//		saveDocuments(onboardingDTO.getDocuments(), employee);
//		
//		// Step 7: Update Category Info (Tab 7) - Update Employee entity
//		updateCategoryInfo(onboardingDTO.getCategoryInfo(), employee);
//		
//		// Step 8: Save Bank Info (Tab 8) - 1-2 bank detail records
//		saveBankInfo(onboardingDTO.getBankInfo(), employee);
//		
//		// Add the generated emp_id to the response DTO
//		if (onboardingDTO.getBasicInfo() != null) {
//			onboardingDTO.getBasicInfo().setEmpId(employee.getEmpId());
//		}
//		
//		// Return the same DTO that was posted (what you posted, that's what you get back)
//		// Only the emp_id is added to the response
//		return onboardingDTO;
//	}
//
//	// Tab 1: Basic Info
//	private Employee saveBasicInfo(BasicInfoDTO basicInfo) {
//		if (basicInfo == null) {
//			throw new ResourceNotFoundException("Basic Info is required");
//		}
//
//		// Save Employee - Set fields manually (avoid ModelMapper for dates to prevent conversion issues)
//		Employee employee = new Employee();
//		employee.setFirst_name(basicInfo.getFirstName());
//		employee.setLast_name(basicInfo.getLastName());
//		employee.setDate_of_join(basicInfo.getDateOfJoin()); // Already java.sql.Date from DTO
//		employee.setPrimary_mobile_no(basicInfo.getPrimaryMobileNo());
//		employee.setEmail(basicInfo.getEmail());
//		
//		// Generate username and password (required NOT NULL columns)
//		String username = (basicInfo.getFirstName() + "." + basicInfo.getLastName()).toLowerCase();
//		// Limit username to 50 characters (database constraint)
//		if (username.length() > 50) {
//			username = username.substring(0, 50);
//		}
//		employee.setUser_name(username);
//		employee.setPassword("Temp@123"); // Default temporary password
//		
//		employee.setPassout_year(0); // Default value
//		employee.setIs_active(1);
//		employee.setStatus("ACTIVE");
//
//		// Set foreign keys - Only fetch records where is_active = 1
//		if (basicInfo.getGenderId() != null) {
//			employee.setGender(genderRepository.findByIdAndIsActive(basicInfo.getGenderId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active Gender not found")));
//		}
//		if (basicInfo.getDesignationId() != null) {
//			employee.setDesignation(designationRepository.findByIdAndIsActive(basicInfo.getDesignationId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active Designation not found")));
//		}
//		if (basicInfo.getDepartmentId() != null) {
//			employee.setDepartment(departmentRepository.findByIdAndIsActive(basicInfo.getDepartmentId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active Department not found")));
//		}
//		if (basicInfo.getCategoryId() != null) {
//			employee.setCategory(categoryRepository.findByIdAndIsActive(basicInfo.getCategoryId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active Category not found")));
//		}
//		if (basicInfo.getEmpTypeId() != null) {
//			employee.setEmployee_type_id(employeeTypeRepository.findByIdAndIsActive(basicInfo.getEmpTypeId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active EmployeeType not found")));
//		}
//		if (basicInfo.getEmpWorkModeId() != null) {
//			employee.setWorkingMode_id(workingModeRepository.findByIdAndIsActive(basicInfo.getEmpWorkModeId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active WorkingMode not found")));
//		}
//		if (basicInfo.getJoinTypeId() != null) {
//			employee.setJoin_type_id(joiningAsRepository.findByIdAndIsActive(basicInfo.getJoinTypeId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active JoiningAs not found")));
//		}
//		if (basicInfo.getModeOfHiringId() != null) {
//			employee.setModeOfHiring_id(modeOfHiringRepository.findByIdAndIsActive(basicInfo.getModeOfHiringId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active ModeOfHiring not found")));
//		}
//		
//		// Set default emp_check_list_status_id to 2 (required NOT NULL column)
//		employee.setEmp_check_list_status_id(employeeCheckListStatusRepository.findById(2)
//				.orElseThrow(() -> new ResourceNotFoundException("EmployeeCheckListStatus with ID 2 not found")));
//		
//		// Handle employee references - Only fetch active employees (is_active = 1)
//		if (basicInfo.getReferenceEmpId() != null) {
//			employee.setEmployee_reference(employeeRepository.findByIdAndIs_active(basicInfo.getReferenceEmpId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active Reference Employee not found with ID: " + basicInfo.getReferenceEmpId())));
//		}
//		if (basicInfo.getHiredByEmpId() != null) {
//			employee.setEmployee_hired(employeeRepository.findByIdAndIs_active(basicInfo.getHiredByEmpId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active Hired By Employee not found with ID: " + basicInfo.getHiredByEmpId())));
//		}
//		if (basicInfo.getManagerId() != null) {
//			employee.setEmployee_manager_id(employeeRepository.findByIdAndIs_active(basicInfo.getManagerId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active Manager not found with ID: " + basicInfo.getManagerId())));
//		}
//		if (basicInfo.getReportingManagerId() != null) {
//			employee.setEmployee_reporting_id(employeeRepository.findByIdAndIs_active(basicInfo.getReportingManagerId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active Reporting Manager not found with ID: " + basicInfo.getReportingManagerId())));
//		}
//		if (basicInfo.getReplacedByEmpId() != null) {
//			employee.setEmployee_replaceby_id(employeeRepository.findByIdAndIs_active(basicInfo.getReplacedByEmpId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active Replaced By Employee not found with ID: " + basicInfo.getReplacedByEmpId())));
//		}
//
//		employee = employeeRepository.save(employee);
//
//		// Save EmpPfDetails first (as EmpDetails references it)
//		EmpPfDetails empPfDetails = null;
//		if (basicInfo.getPreUanNum() != null || basicInfo.getUanNo() != null || basicInfo.getPreEsiNum() != null 
//				|| basicInfo.getEsiNo() != null || basicInfo.getPfNo() != null) {
//			empPfDetails = new EmpPfDetails();
//			empPfDetails.setEmployee_id(employee);
//			empPfDetails.setPf_no(basicInfo.getPfNo());
//			empPfDetails.setPf_join_date(basicInfo.getPfJoinDate());
//			empPfDetails.setPre_uan_num(basicInfo.getPreUanNum());
//			empPfDetails.setUan_no(basicInfo.getUanNo());
//			empPfDetails.setPre_esi_num(basicInfo.getPreEsiNum());
//			empPfDetails.setEsi_no(basicInfo.getEsiNo());
//			empPfDetails.setIs_active(1);
//			empPfDetails = empPfDetailsRepository.save(empPfDetails);
//		}
//
//		// Save EmpDetails - Set fields manually (avoid ModelMapper for dates)
//		// Note: Column names match database schema (adhaar_no, pancard_no, personal_email, etc.)
//		EmpDetails empDetails = new EmpDetails();
//		empDetails.setEmployee_id(employee);
//		empDetails.setAdhaar_name(basicInfo.getAdhaarName());
//		empDetails.setDate_of_birth(basicInfo.getDateOfBirth()); // Already java.sql.Date from DTO
//		empDetails.setPersonal_email(basicInfo.getEmail()); // Database column is personal_email
//		empDetails.setEmergency_ph_no(""); // Required NOT NULL - set empty string if not provided
//		empDetails.setAdhaar_no(basicInfo.getAadharNum()); // Database column is adhaar_no
//		empDetails.setPancard_no(basicInfo.getPancardNum()); // Database column is pancard_no
//		empDetails.setAdhaar_enrolment_no(basicInfo.getAadharEnrolmentNum()); // Database column is adhaar_enrolment_no
//		empDetails.setPassout_year(0); // Transient field - won't be saved
//		empDetails.setIs_active(1);
//		empDetails.setStatus("ACTIVE");
//
//		// Required NOT NULL fields - blood_group_id, caste_id, religion_id, marital_status_id
//		if (basicInfo.getBloodGroupId() != null) {
//			empDetails.setBloodGroup_id(bloodGroupRepository.findById(basicInfo.getBloodGroupId())
//					.orElseThrow(() -> new ResourceNotFoundException("BloodGroup not found")));
//		} else {
//			throw new ResourceNotFoundException("BloodGroup ID is required (NOT NULL column)");
//		}
//
//		if (basicInfo.getCasteId() != null) {
//			empDetails.setCaste_id(casteRepository.findById(basicInfo.getCasteId())
//					.orElseThrow(() -> new ResourceNotFoundException("Caste not found")));
//		} else {
//			throw new ResourceNotFoundException("Caste ID is required (NOT NULL column)");
//		}
//
//		if (basicInfo.getReligionId() != null) {
//			empDetails.setReligion_id(relegionRepository.findById(basicInfo.getReligionId())
//					.orElseThrow(() -> new ResourceNotFoundException("Religion not found")));
//		} else {
//			throw new ResourceNotFoundException("Religion ID is required (NOT NULL column)");
//		}
//
//		if (basicInfo.getMaritalStatusId() != null) {
//			empDetails.setMarital_status_id(maritalStatusRepository.findByIdAndIsActive(basicInfo.getMaritalStatusId(), 1)
//					.orElseThrow(() -> new ResourceNotFoundException("Active MaritalStatus not found")));
//		} else {
//			throw new ResourceNotFoundException("MaritalStatus ID is required (NOT NULL column)");
//		}
//		// Note: emp_pf_esi_uan_info_id column does NOT exist in sce_emp_detl table
//		// Relationship removed - EmpPfDetails is saved separately
//		// if (empPfDetails != null) {
//		// 	empDetails.setEmp_pf_esi_uan_info_id(empPfDetails);
//		// }
//
//		empDetailsRepository.save(empDetails);
//
//		return employee;
//	}
//
//	// Tab 2: Address Info
//	/**
//	 * Saves address information for employee
//	 * 
//	 * Behavior:
//	 * - Always saves currentAddress (if provided) as "CURRENT" type
//	 * - If permanentAddressSameAsCurrent = true:
//	 *   → Uses currentAddress data for permanent address (ignores permanentAddress field)
//	 *   → Saves as "PERMANENT" type using currentAddress data
//	 * - If permanentAddressSameAsCurrent = false/null:
//	 *   → Uses permanentAddress data (if provided) and saves as "PERMANENT" type
//	 */
//	private void saveAddressInfo(AddressInfoDTO addressInfo, Employee employee) {
//		if (addressInfo == null) return;
//
//		// Save Current Address (Required)
//		// Note: addrs_type is varchar(5), so using "CURR" (4 chars) instead of "CURRENT" (6 chars)
//		if (addressInfo.getCurrentAddress() != null) {
//			EmpaddressInfo currentAddr = createAddressEntity(addressInfo.getCurrentAddress(), employee, "CURR");
//			empaddressInfoRepository.save(currentAddr);
//		}
//
//		// Save Permanent Address
//		// Note: addrs_type is varchar(5), so using "PERM" (4 chars) instead of "PERMANENT" (8 chars)
//		if (Boolean.TRUE.equals(addressInfo.getPermanentAddressSameAsCurrent())) {
//			// permanentAddressSameAsCurrent = true: Use currentAddress for permanent address
//			// Note: permanentAddress field is IGNORED when this flag is true
//			if (addressInfo.getCurrentAddress() != null) {
//				EmpaddressInfo permanentAddr = createAddressEntity(addressInfo.getCurrentAddress(), employee, "PERM");
//				empaddressInfoRepository.save(permanentAddr);
//			}
//		} else {
//			// permanentAddressSameAsCurrent = false/null: Use separate permanentAddress
//			if (addressInfo.getPermanentAddress() != null) {
//				EmpaddressInfo permanentAddr = createAddressEntity(addressInfo.getPermanentAddress(), employee, "PERM");
//				empaddressInfoRepository.save(permanentAddr);
//			}
//		}
//	}
//
//	private EmpaddressInfo createAddressEntity(AddressInfoDTO.AddressDTO addressDTO, Employee employee, String addressType) {
//		EmpaddressInfo address = new EmpaddressInfo();
//		address.setAddrs_type(addressType);
//		address.setHouse_no(addressDTO.getAddressLine1());
//		address.setLandmark(addressDTO.getAddressLine2() + " " + (addressDTO.getAddressLine3() != null ? addressDTO.getAddressLine3() : ""));
//		address.setPostal_code(addressDTO.getPin());
//		address.setEmrg_contact_no(Long.parseLong(addressDTO.getPhoneNumber() != null ? addressDTO.getPhoneNumber() : "0"));
//		address.setIs_active(1);
//		
//		// Required NOT NULL - foreign key to sce_emp
//		address.setEmp_id(employee);
//
//		// Required NOT NULL fields - country_id, state_id, city_id
//		if (addressDTO.getCountryId() != null) {
//			address.setCountry_id(countryRepository.findById(addressDTO.getCountryId())
//					.orElseThrow(() -> new ResourceNotFoundException("Country not found")));
//		} else {
//			throw new ResourceNotFoundException("Country ID is required (NOT NULL column)");
//		}
//		if (addressDTO.getStateId() != null) {
//			address.setState_id(stateRepository.findById(addressDTO.getStateId())
//					.orElseThrow(() -> new ResourceNotFoundException("State not found")));
//		} else {
//			throw new ResourceNotFoundException("State ID is required (NOT NULL column)");
//		}
//		if (addressDTO.getCityId() != null) {
//			address.setCity_id(cityRepository.findById(addressDTO.getCityId())
//					.orElseThrow(() -> new ResourceNotFoundException("City not found")));
//		} else {
//			throw new ResourceNotFoundException("City ID is required (NOT NULL column)");
//		}
//		
//		// Note: district_id column does NOT exist in sce_emp_addrs table
//		// Relationship removed - if needed in future, add column to database first
//		// if (addressDTO.getDistrictId() != null) {
//		// 	address.setDistrict_id(districtRepository.findById(addressDTO.getDistrictId())
//		// 			.orElseThrow(() -> new ResourceNotFoundException("District not found")));
//		// }
//
//		return address;
//	}
//
//	// Tab 3: Family Info - Dynamic Family Members
//	private void saveFamilyInfo(FamilyInfoDTO familyInfo, Employee employee) {
//		if (familyInfo == null || familyInfo.getFamilyMembers() == null || familyInfo.getFamilyMembers().isEmpty()) {
//			return;
//		}
//
//		// Save all family members dynamically (Father, Mother, Spouse, Son, Daughter, etc.)
//		for (FamilyInfoDTO.FamilyMemberDTO memberDTO : familyInfo.getFamilyMembers()) {
//			if (memberDTO != null) {
//				EmpFamilyDetails familyMember = createFamilyMemberEntity(memberDTO, employee);
//				empFamilyDetailsRepository.save(familyMember);
//			}
//		}
//	}
//
//	private EmpFamilyDetails createFamilyMemberEntity(FamilyInfoDTO.FamilyMemberDTO memberDTO, Employee employee) {
//		EmpFamilyDetails familyMember = new EmpFamilyDetails();
//		
//		// Required NOT NULL - foreign key to sce_emp
//		familyMember.setEmpId(employee);
//		
//		familyMember.setFirst_name(memberDTO.getFirstName());
//		familyMember.setLast_name(memberDTO.getLastName());
//		familyMember.setIs_late(memberDTO.getIsLate() != null && memberDTO.getIsLate() ? "Y" : "N");
//		familyMember.setOccupation(memberDTO.getOccupation());
//		familyMember.setNationality(memberDTO.getNationality());
//		familyMember.setIs_active(1);
//
//		// Required NOT NULL fields - gender_id, blood_group_id, relation_id, nationality
//		if (memberDTO.getGenderId() != null) {
//			familyMember.setGender_id(genderRepository.findById(memberDTO.getGenderId())
//					.orElseThrow(() -> new ResourceNotFoundException("Gender not found")));
//		} else {
//			throw new ResourceNotFoundException("Gender ID is required (NOT NULL column)");
//		}
//
//		if (memberDTO.getBloodGroupId() != null) {
//			familyMember.setBlood_group_id(bloodGroupRepository.findById(memberDTO.getBloodGroupId())
//					.orElseThrow(() -> new ResourceNotFoundException("BloodGroup not found")));
//		} else {
//			throw new ResourceNotFoundException("BloodGroup ID is required (NOT NULL column)");
//		}
//
//		if (memberDTO.getRelationId() != null) {
//			familyMember.setRelation_id(relationRepository.findById(memberDTO.getRelationId())
//					.orElseThrow(() -> new ResourceNotFoundException("Relation not found")));
//		} else {
//			throw new ResourceNotFoundException("Relation ID is required (NOT NULL column)");
//		}
//
//		return familyMember;
//	}
//
//	// Tab 4: Previous Employer Info
//	private void savePreviousEmployerInfo(PreviousEmployerInfoDTO previousEmployerInfo, Employee employee) {
//		if (previousEmployerInfo == null || previousEmployerInfo.getPreviousEmployers() == null) return;
//
//		for (PreviousEmployerInfoDTO.EmployerDetailsDTO employerDTO : previousEmployerInfo.getPreviousEmployers()) {
//			EmpExperienceDetails experience = new EmpExperienceDetails();
//			
//			// Required NOT NULL - foreign key to sce_emp
//			experience.setEmployee_id(employee);
//			
//			// Required NOT NULL fields
//			if (employerDTO.getCompanyName() != null) {
//				experience.setPre_organigation_name(employerDTO.getCompanyName());
//			} else {
//				throw new ResourceNotFoundException("Company Name is required (NOT NULL column)");
//			}
//			
//			if (employerDTO.getFromDate() != null) {
//				experience.setDate_of_join(employerDTO.getFromDate()); // Already java.sql.Date from DTO
//			} else {
//				throw new ResourceNotFoundException("From Date is required (NOT NULL column)");
//			}
//			
//			if (employerDTO.getToDate() != null) {
//				experience.setDate_of_leave(employerDTO.getToDate()); // Already java.sql.Date from DTO
//			} else {
//				throw new ResourceNotFoundException("To Date is required (NOT NULL column)");
//			}
//			
//			if (employerDTO.getDesignation() != null) {
//				experience.setDesignation(employerDTO.getDesignation());
//			} else {
//				throw new ResourceNotFoundException("Designation is required (NOT NULL column)");
//			}
//			
//			if (employerDTO.getLeavingReason() != null) {
//				experience.setLeaving_reason(employerDTO.getLeavingReason());
//			} else {
//				throw new ResourceNotFoundException("Leaving Reason is required (NOT NULL column)");
//			}
//			
//			if (employerDTO.getNatureOfDuties() != null) {
//				experience.setNature_of_duties(employerDTO.getNatureOfDuties());
//			} else {
//				throw new ResourceNotFoundException("Nature of Duties is required (NOT NULL column)");
//			}
//			
//			// Combine address lines for company_addr (Required NOT NULL)
//			String companyAddress = employerDTO.getCompanyAddressLine1() != null ? employerDTO.getCompanyAddressLine1() : "";
//			if (employerDTO.getCompanyAddressLine2() != null) {
//				companyAddress += " " + employerDTO.getCompanyAddressLine2();
//			}
//			if (companyAddress.trim().isEmpty()) {
//				throw new ResourceNotFoundException("Company Address is required (NOT NULL column)");
//			}
//			experience.setCompany_addr(companyAddress.trim());
//			
//			// Required NOT NULL
//			experience.setGross_salary(employerDTO.getGrossSalaryPerMonth() != null ? employerDTO.getGrossSalaryPerMonth() : 0);
//			
//			experience.setIs_active(1);
//			experience.setPre_chaitanya_id(employerDTO.getPreChaitanyaId() != null ? employerDTO.getPreChaitanyaId() : 0);
//
//			empExperienceDetailsRepository.save(experience);
//		}
//	}
//
//	// Tab 5: Qualification
//	private void saveQualifications(QualificationDTO qualification, Employee employee) {
//		if (qualification == null || qualification.getQualifications() == null) return;
//
//		Integer highestQualificationId = null;
//
//		for (QualificationDTO.QualificationDetailsDTO qualDTO : qualification.getQualifications()) {
//			EmpQualification empQual = new EmpQualification();
//			empQual.setEmp_id(employee);
//			empQual.setPassedout_year(qualDTO.getPassedOutYear());
//			empQual.setSpecialization(qualDTO.getSpecialization());
//			empQual.setUniversity(qualDTO.getUniversity());
//			empQual.setInstitute(qualDTO.getInstitute());
//
//			if (qualDTO.getQualificationId() != null) {
//				empQual.setQualification_id(qualificationRepository.findById(qualDTO.getQualificationId())
//						.orElseThrow(() -> new ResourceNotFoundException("Qualification not found")));
//			}
//
//			if (qualDTO.getQualificationDegreeId() != null) {
//				empQual.setQualification_degree_id(qualificationDegreeRepository.findById(qualDTO.getQualificationDegreeId())
//						.orElseThrow(() -> new ResourceNotFoundException("QualificationDegree not found")));
//			}
//
//			empQual.setIs_active(1);
//
//		empQualificationRepository.save(empQual);
//
//			if (Boolean.TRUE.equals(qualDTO.getIsHighest())) {
//				highestQualificationId = qualDTO.getQualificationId();
//			}
//		}
//
//		// Update Employee with highest qualification
//		if (highestQualificationId != null) {
//			employee.setQualification_id(qualificationRepository.findById(highestQualificationId)
//					.orElseThrow(() -> new ResourceNotFoundException("Qualification not found")));
//			employeeRepository.save(employee);
//		}
//	}
//
//	// Tab 6: Documents
//	private void saveDocuments(DocumentDTO documents, Employee employee) {
//		if (documents == null || documents.getDocuments() == null) return;
//
//		for (DocumentDTO.DocumentDetailsDTO docDTO : documents.getDocuments()) {
//			EmpDocuments doc = new EmpDocuments();
//			
//			// Required NOT NULL - foreign key to sce_emp
//			doc.setEmp_id(employee);
//			
//			doc.setDoc_path(docDTO.getDocPath());
//			doc.setSsc_no(docDTO.getSscNo());
//			doc.setIs_verified(docDTO.getIsVerified() != null && docDTO.getIsVerified() ? 1 : 0);
//			doc.setIs_active(1);
//
//			// Required NOT NULL - foreign key to sce_doc_type
//			if (docDTO.getDocTypeId() != null) {
//				doc.setEmp_doc_type_id(empDocTypeRepository.findById(docDTO.getDocTypeId())
//						.orElseThrow(() -> new ResourceNotFoundException("DocumentType not found")));
//			} else {
//				throw new ResourceNotFoundException("Document Type ID is required (NOT NULL column)");
//			}
//
//			empDocumentsRepository.save(doc);
//		}
//	}
//
//	// Tab 7: Category Info
//	private void updateCategoryInfo(CategoryInfoDTO categoryInfo, Employee employee) {
//		if (categoryInfo == null) return;
//
//		if (categoryInfo.getEmployeeTypeId() != null) {
//			employee.setEmployee_type_id(employeeTypeRepository.findById(categoryInfo.getEmployeeTypeId())
//					.orElseThrow(() -> new ResourceNotFoundException("EmployeeType not found")));
//		}
//		if (categoryInfo.getDepartmentId() != null) {
//			employee.setDepartment(departmentRepository.findById(categoryInfo.getDepartmentId())
//					.orElseThrow(() -> new ResourceNotFoundException("Department not found")));
//		}
//		if (categoryInfo.getDesignationId() != null) {
//			employee.setDesignation(designationRepository.findById(categoryInfo.getDesignationId())
//					.orElseThrow(() -> new ResourceNotFoundException("Designation not found")));
//		}
//
//		employeeRepository.save(employee);
//	}
//
//	// Tab 8: Bank Info
//	private void saveBankInfo(BankInfoDTO bankInfo, Employee employee) {
//		if (bankInfo == null) return;
//
//		// Save Personal Account
//		if (bankInfo.getPersonalAccount() != null) {
//			BankDetails personalAccount = new BankDetails();
//			personalAccount.setEmp_id(employee);
//			personalAccount.setAcc_type("PERSONAL");
//			personalAccount.setBank_name(bankInfo.getPersonalAccount().getBankName());
//			personalAccount.setBank_holder_name(bankInfo.getPersonalAccount().getAccountHolderName());
//			// Required NOT NULL - parse as Long (database column is int8 - bigint)
//			if (bankInfo.getPersonalAccount().getAccountNo() != null) {
//				try {
//					Long accNoLong = Long.parseLong(bankInfo.getPersonalAccount().getAccountNo());
//					personalAccount.setAcc_no(accNoLong);
//				} catch (NumberFormatException e) {
//					throw new ResourceNotFoundException("Invalid account number format. Account number must be numeric.");
//				}
//			} else {
//				throw new ResourceNotFoundException("Account number is required (NOT NULL column)");
//			}
//			
//			// Required NOT NULL
//			if (bankInfo.getPersonalAccount().getIfscCode() != null) {
//				personalAccount.setIfsc_code(bankInfo.getPersonalAccount().getIfscCode());
//			} else {
//				throw new ResourceNotFoundException("IFSC Code is required (NOT NULL column)");
//			}
//			
//			// Required NOT NULL - set default to 0 if not provided
//			personalAccount.setNet_payable(0.0f);
//			personalAccount.setIs_active(1);
//			bankDetailsRepository.save(personalAccount);
//		}
//
//		// Save Salary Account
//		if (bankInfo.getSalaryAccount() != null) {
//			BankDetails salaryAccount = new BankDetails();
//			salaryAccount.setEmp_id(employee);
//			salaryAccount.setAcc_type("SALARY");
//			salaryAccount.setBank_branch(bankInfo.getSalaryAccount().getPayableAt());
//			
//			// Required NOT NULL - bank holder name
//			if (bankInfo.getSalaryAccount().getAccountHolderName() != null && !bankInfo.getSalaryAccount().getAccountHolderName().trim().isEmpty()) {
//				salaryAccount.setBank_holder_name(bankInfo.getSalaryAccount().getAccountHolderName());
//			} else {
//				// Fallback to employee name if not provided
//				String employeeName = employee.getFirst_name() + " " + employee.getLast_name();
//				salaryAccount.setBank_holder_name(employeeName.trim());
//			}
//			
//			// Required NOT NULL - parse as Long (database column is int8 - bigint)
//			if (bankInfo.getSalaryAccount().getAccountNo() != null) {
//				try {
//					Long accNoLong = Long.parseLong(bankInfo.getSalaryAccount().getAccountNo());
//					salaryAccount.setAcc_no(accNoLong);
//				} catch (NumberFormatException e) {
//					throw new ResourceNotFoundException("Invalid account number format. Account number must be numeric.");
//				}
//			} else {
//				throw new ResourceNotFoundException("Account number is required (NOT NULL column)");
//			}
//			
//			// Required NOT NULL
//			if (bankInfo.getSalaryAccount().getIfscCode() != null) {
//				salaryAccount.setIfsc_code(bankInfo.getSalaryAccount().getIfscCode());
//			} else {
//				throw new ResourceNotFoundException("IFSC Code is required (NOT NULL column)");
//			}
//			
//			// Required NOT NULL - set default to 0 if not provided
//			salaryAccount.setNet_payable(0.0f);
//			salaryAccount.setIs_active(1);
//			bankDetailsRepository.save(salaryAccount);
//		}
//	}
//}
//
