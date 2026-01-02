package com.employee.service;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.dto.AddressResponseDTO;
import com.employee.dto.BankInfoGetDTO;
import com.employee.dto.CampusPrincipalDTO;
import com.employee.dto.ChequeDetailsDto;
import com.employee.dto.EmpExperienceDetailsDTO;
import com.employee.dto.EmpFamilyDetailsDTO;
//import com.employee.dto.EmpQualificationDetailsDTO;
import com.employee.dto.EmployeeAgreementDetailsDto;
import com.employee.dto.EmployeeBankDetailsResponseDTO;
import com.employee.dto.EmployeeCampusInfoDTO;
import com.employee.dto.EmployeeCurrentInfoDTO;
import com.employee.dto.EmployeeCurrentInfoDTO.SubjectInfo;
import com.employee.dto.EmployeeRelationDTO;
import com.employee.dto.FamilyMemberInOrgDTO;
import com.employee.dto.QualificationDetailsDto;
import com.employee.entity.BankDetails;
import com.employee.entity.Campus;
import com.employee.entity.CampusContact;
import com.employee.entity.EmpChequeDetails;
import com.employee.entity.EmpExperienceDetails;
import com.employee.entity.EmpFamilyDetails;
import com.employee.entity.EmpQualification;
import com.employee.entity.EmpSubject;
import com.employee.entity.EmpaddressInfo;
import com.employee.entity.Employee;
import com.employee.entity.EmployeeBasicInfoView;
import com.employee.repository.BankDetailsRepository;
import com.employee.repository.CampusContactRepository;
import com.employee.repository.EmpBasicInfoViewRepo;
import com.employee.repository.EmpChequeDetailsRepository;
import com.employee.repository.EmpExperienceDetailsRepository;
import com.employee.repository.EmpFamilyDetailsRepository;
import com.employee.repository.EmpQualificationRepository;
import com.employee.repository.EmpSubjectRepository;
import com.employee.repository.EmpaddressInfoRepository;
import com.employee.repository.EmployeeRepository;

@Service
public class HREmpDetlService {
	@Autowired
    private EmpFamilyDetailsRepository empFamilyDetailsRepository;
	
	@Autowired EmpaddressInfoRepository empAddressInfoRepository;
	@Autowired EmployeeRepository employeeRepository;
	@Autowired BankDetailsRepository bankDetailsRepository;
	@Autowired EmpSubjectRepository empSubjectRepository;
	@Autowired EmpExperienceDetailsRepository empExperienceDetailsRepository;
	@Autowired CampusContactRepository campusContactRepository;
	@Autowired EmpBasicInfoViewRepo employeeBasicInfoRepository;
	@Autowired EmpChequeDetailsRepository empChequeDetailsRepository;
	@Autowired EmpQualificationRepository empQualificationRepository;

	public List<EmpFamilyDetailsDTO> getFamilyMembersByPayrollId(String payrollId) {
        List<EmpFamilyDetails> familyList =
                empFamilyDetailsRepository.findByEmpId_PayrollIdAndIsActive(payrollId, 1);

        return familyList.stream().map(fam -> {
            EmpFamilyDetailsDTO dto = new EmpFamilyDetailsDTO();
            dto.setEmpFamilyDetlId(fam.getEmp_family_detl_id());
            dto.setFirstName(fam.getFirst_name());
            dto.setLastName(fam.getLast_name());
            dto.setOccupation(fam.getOccupation());
            dto.setGender(fam.getGender_id().getGenderName());
            dto.setBloodGroup(fam.getBlood_group_id().getBlood_group_name());
            dto.setNationality(fam.getNationality());
            dto.setRelation(fam.getRelation_id().getStudentRelationType());
            dto.setIsDependent(fam.getIs_dependent());
            dto.setIsLate(fam.getIs_late());
            dto.setEmail(fam.getEmail());
            dto.setContactNumber(fam.getContact_no()); // ✅ correct field name
            return dto;
        }).collect(Collectors.toList());
    }
	
	public Map<String, List<AddressResponseDTO>> getAddressByPayrollIdGrouped(String payrollId) {
	    List<EmpaddressInfo> addresses = empAddressInfoRepository.findByEmpId_PayrollId(payrollId);

	    // Convert entity list into DTO list grouped by address type
	    return addresses.stream()
	            .map(address -> new AddressResponseDTO(
	                    address.getAddrs_type(),
	                    address.getHouse_no(),
	                    address.getLandmark(),
	                    address.getPostal_code(),
	                    address.getCity_id() != null ? address.getCity_id().getCityName() : null,
	                    address.getState_id() != null ? address.getState_id().getStateName() : null,
	                    address.getCountry_id() != null ? address.getCountry_id().getCountryName() : null
	            ))
	            .collect(Collectors.groupingBy(
	                    AddressResponseDTO::getAddressType,
	                    LinkedHashMap::new,
	                    Collectors.toList()
	            ));
	}
	
	 public List<FamilyMemberInOrgDTO> getFamilyMembersInOrganization(String payrollId) {
	        // Step 1: Get the main employee
	        Employee employee = employeeRepository.findByPayrollId(payrollId)
	                .orElseThrow(() -> new RuntimeException("Employee not found for payrollId: " + payrollId));

	        // Step 2: Get family records
	        List<EmpFamilyDetails> familyList = empFamilyDetailsRepository.findByEmpId_EmpId(employee.getEmpId());

	        // Step 3: Filter and map to DTO
	        return familyList.stream()
	                .filter(f -> f.getIsSriChaitanyaEmp() == 1 && f.getParentEmpId() != null)
	                .map(f -> {
	                    Employee parent = f.getParentEmpId();
	                    return new FamilyMemberInOrgDTO(
	                            parent.getFirst_name() + " " + parent.getLast_name(),
	                            parent.getPayrollId(),
	                            parent.getEmail(),
	                            parent.getPrimary_mobile_no(),
	                            parent.getDesignation() != null ? parent.getDesignation().getDesignationName() : null
	                    );
	                })
	                .collect(Collectors.toList());
	    }
	// 🔹 Manager Details
	    public EmployeeRelationDTO getManagerDetails(String payrollId) {
	        Employee employee = employeeRepository.findByPayrollId(payrollId)
	                .orElseThrow(() -> new RuntimeException("Employee not found"));

	        Employee manager = employee.getEmployee_manager_id();
	        return mapToDTO(manager);
	    }

	    // 🔹 Reference Details
	    public EmployeeRelationDTO getReferenceDetails(String payrollId) {
	        Employee employee = employeeRepository.findByPayrollId(payrollId)
	                .orElseThrow(() -> new RuntimeException("Employee not found"));

	        Employee reference = employee.getEmployee_reference();
	        return mapToDTO(reference);
	    }

	    // 🔹 Reporting Manager Details
	    public EmployeeRelationDTO getReportingManagerDetails(String payrollId) {
	        Employee employee = employeeRepository.findByPayrollId(payrollId)
	                .orElseThrow(() -> new RuntimeException("Employee not found"));

	        Employee reportingManager = employee.getEmployee_reporting_id();
	        return mapToDTO(reportingManager);
	    }

	    // 🔹 Utility Mapper
	    private EmployeeRelationDTO mapToDTO(Employee emp) {
	        if (emp == null) return null;

	        return new EmployeeRelationDTO(
	                emp.getFirst_name() + " " + emp.getLast_name(),
	                emp.getPayrollId(),
	                emp.getEmail(),
	                emp.getPrimary_mobile_no(),
	                emp.getDesignation() != null ? emp.getDesignation().getDesignationName() : null
	        );
	    }
	    

	    public EmployeeBankDetailsResponseDTO getBankDetailsByPayrollId(String payrollId) {

	        // ✅ 1. Find employee
	        Optional<Employee> employeeOpt = employeeRepository.findByPayrollId(payrollId);
	        if (employeeOpt.isEmpty()) {
	            throw new RuntimeException("Employee not found for payrollId: " + payrollId);
	        }

	        Employee employee = employeeOpt.get();

	        // ✅ 2. Fetch active bank details
	        List<BankDetails> bankDetailsList = bankDetailsRepository.findActiveBankDetailsByEmpId(employee.getEmpId());

	        if (bankDetailsList.isEmpty()) {
	            throw new RuntimeException("No bank details found for payrollId: " + payrollId);
	        }

	        BankInfoGetDTO personalBankInfo = null;
	        BankInfoGetDTO salaryAccountInfo = null;

	        // ✅ 3. Map entity → DTO
	        for (BankDetails bank : bankDetailsList) {
	            BankInfoGetDTO dto = new BankInfoGetDTO();
	            dto.setPaymentType(bank.getEmpPaymentTypeId() != null ? bank.getEmpPaymentTypeId().getPaymentType() : null);
	            dto.setBankName(bank.getBankName());
	            dto.setBankBranch(bank.getBankBranch());
	            dto.setPersonalAccountHolderName(bank.getBankHolderName());
	            dto.setPersonalAccountNumber(bank.getAccNo());
	            dto.setIfscCode(bank.getIfscCode());
	            dto.setPayableAt(bank.getBankStatementChequePath());

	            // Handle null safely
	            String isSalaryLessThan40k = (bank.getNetPayable() == null)
	                    ? "N/A"
	                    : (bank.getNetPayable() < 40000 ? "Yes" : "No");
	            dto.setIsSalaryLessThan40000(isSalaryLessThan40k);

	            // ✅ Classify based on accType
	            if ("SALARY".equalsIgnoreCase(bank.getAccType()) || "SALARY ACCOUNT".equalsIgnoreCase(bank.getAccType())) {
	                salaryAccountInfo = dto;
	            } else {
	                personalBankInfo = dto;
	            }
	        }

	        // ✅ 4. Build final DTO response
	        EmployeeBankDetailsResponseDTO response = new EmployeeBankDetailsResponseDTO();
	        response.setPersonalBankInfo(personalBankInfo);
	        response.setSalaryAccountInfo(salaryAccountInfo);

	        return response;
	    }
	    
	    public EmployeeCurrentInfoDTO getCurrentInfoByPayrollId(String payrollId) {

	        // ✅ Use your existing Optional<Employee> method
	        Optional<Employee> optionalEmp = employeeRepository.findByPayrollId(payrollId);

	        if (optionalEmp.isEmpty()) {
	            throw new RuntimeException("Employee not found for payrollId: " + payrollId);
	        }

	        Employee emp = optionalEmp.get();

	        // Fetch subjects assigned to this employee
	        List<EmpSubject> empSubjects = empSubjectRepository.findActiveSubjectsByEmpId(emp.getEmpId());

	        List<SubjectInfo> subjectInfoList = empSubjects.stream()
	                .map(sub -> new SubjectInfo(
	                        sub.getSubjectId() != null ? sub.getSubjectId().getSubjectName() : null,
//	                        sub.getDepartmentId() != null ? sub.getDepartmentId().getDepartmentName() : null,
//	                        sub.getDesignationId() != null ? sub.getDesignationId().getDesignationName() : null,
	                        sub.getAgreeNoPeriod()
	                ))
	                .collect(Collectors.toList());

	        // Prepare final DTO
	        EmployeeCurrentInfoDTO dto = new EmployeeCurrentInfoDTO();
	        dto.setEmployeeName(emp.getFirst_name() + " " + emp.getLast_name());
	        dto.setDateOfJoining(emp.getDate_of_join());
	        dto.setHiredBy(emp.getEmployee_hired() != null
	                ? emp.getEmployee_hired().getFirst_name() + " " + emp.getEmployee_hired().getLast_name()
	                : null);
	        dto.setReferredBy(emp.getEmployee_reference() != null
	                ? emp.getEmployee_reference().getFirst_name() + " " + emp.getEmployee_reference().getLast_name()
	                : null);
	        dto.setSubjects(subjectInfoList);

	        return dto;
	    }
	    
	    public List<EmpExperienceDetailsDTO> getEmployeeExperienceByPayrollId(String payrollId) {

	        // ✅ Step 1: Find employee
	        Optional<Employee> empOpt = employeeRepository.findByPayrollId(payrollId);
	        if (empOpt.isEmpty()) {
	            throw new RuntimeException("Employee not found for payrollId: " + payrollId);
	        }

	        Employee employee = empOpt.get();

	        // ✅ Step 2: Fetch experience records
	        List<EmpExperienceDetails> expList = empExperienceDetailsRepository.findActiveByEmployeeId(employee.getEmpId());

	        if (expList.isEmpty()) {
	            throw new RuntimeException("No experience records found for employee: " + payrollId);
	        }

	        // ✅ Step 3: Convert to DTO list
	        return expList.stream().map(exp -> {
	            EmpExperienceDetailsDTO dto = new EmpExperienceDetailsDTO();
	            dto.setCompanyName(exp.getPreOrzanigationName());
	            dto.setDesignation(exp.getDesignation());
	            dto.setFromDate(exp.getDateOfJoin().toLocalDate());
	            dto.setToDate(exp.getDateOfLeave().toLocalDate());
	            dto.setLeavingReason(exp.getLeavingReason());
	            dto.setCompanyAddress(exp.getCompanyAddr());
	            dto.setNatureOfDuties(exp.getNatureOfDuties());

	            BigDecimal ctc = BigDecimal.valueOf(exp.getGrossSalary());
	            dto.setCtc(ctc);
	            dto.setGrossSalaryPerMonth(ctc.divide(BigDecimal.valueOf(12), 2, BigDecimal.ROUND_HALF_UP));

	            return dto;
	        }).collect(Collectors.toList());
	    }
	    public Optional<EmployeeBasicInfoView> getBasicInfoByPayrollId(String payrollId) {
	        
	        // ==== NEW, MORE EFFICIENT LOGIC ====
	        // We no longer need to find the Employee first.
	        // We can query the EmployeeBasicInfoRepository directly.
	        return employeeBasicInfoRepository.findByPayrollId(payrollId);
	        }
	    
	    public EmployeeAgreementDetailsDto getChequeDetailsByPayrollId(String payrollId) {
	        Optional<Employee> empOpt = employeeRepository.findByPayrollId(payrollId);
	        if (empOpt.isEmpty()) {
	            throw new RuntimeException("Employee not found for payrollId: " + payrollId);
	        }

	        Employee emp = empOpt.get();
	        List<EmpChequeDetails> cheques = empChequeDetailsRepository.findActiveChequesByEmpId(emp.getEmpId());

	        List<ChequeDetailsDto> chequeDtos = cheques.stream()
	                .map(chq -> new ChequeDetailsDto(
	                        chq.getChequeNo(),
	                        chq.getChequeBankName(),
	                        chq.getChequeBankIfscCode()
	                ))
	                .collect(Collectors.toList());

	        EmployeeAgreementDetailsDto response = new EmployeeAgreementDetailsDto();
	        response.setAgreementCompany(
	                emp.getAgreementOrgId() != null ? emp.getAgreementOrgId().getOrganizationName() : "N/A"
	        );
	        response.setAgreementType(emp.getAgreementType());
	        response.setNoOfCheques(chequeDtos.size());
	        response.setCheques(chequeDtos);

	        return response;
	    }
	    
	    public EmployeeCampusInfoDTO getEmployeeCampusInfo(String payrollId) {
	        
	        // 1. Fetch the employee by payrollId
	        Employee employee = employeeRepository.findByPayrollId(payrollId)
	                .orElseThrow(() -> new RuntimeException("Employee not found with payrollId: " + payrollId));

	        Campus campus = employee.getCmpsId();
	        if (campus == null) {
	            throw new RuntimeException("Employee is not associated with any campus.");
	        }

	        EmployeeCampusInfoDTO dto = new EmployeeCampusInfoDTO();

	        // 2. Populate Top Card (Current Campus Info)
	        dto.setCampusName(campus.getCampusName());
	        dto.setCampusCode(campus.getCmps_code());
	        dto.setCampusType(campus.getCmps_type());

	        if (employee.getDesignation() != null) {
	            dto.setDesignationName(employee.getDesignation().getDesignationName()); // Assumes getter
	        }
	        if (employee.getWorkingMode_id() != null) {
	            dto.setWorkMode(employee.getWorkingMode_id().getWorkModeType()); // Assumes getter
	        }
	        if (employee.getJoin_type_id() != null) {
	            dto.setJoiningAs(employee.getJoin_type_id().getJoinType()); // Assumes getter
	        }
	        if (employee.getEmployee_replaceby_id() != null) {
	            dto.setReplacementEmployeeName(
	                    employee.getEmployee_replaceby_id().getFirst_name() + " " +
	                    employee.getEmployee_replaceby_id().getLast_name()
	            );
	        }

	        // 3. Populate Principal Card (Find by Designation "Principal")
	        Optional<CampusContact> principalOpt = campusContactRepository
	                .findByCmpsIdAndDesignation(campus, "PRINCIPAL"); // <-- Assuming designation is "Principal"

	        if (principalOpt.isPresent()) {
	            CampusContact principal = principalOpt.get();
	            CampusPrincipalDTO pDto = new CampusPrincipalDTO(
	                    principal.getEmpName(),
	                    principal.getDesignation(),
	                    principal.getContactNo(),
	                    principal.getEmail()
	            );
	            dto.setPrincipalInfo(pDto);
	        }

	        // 4. Populate Campus Address Card
//	        CampusAddressDTO aDto = new CampusAddressDTO();
//	        aDto.setCampusName(campus.getCampusName());
//	        
//	        if (campus.getCity() != null) {
//	            aDto.setCity(campus.getCity().getName()); // Assumes getter
//	        }
//	        if (campus.getState() != null) {
//	            aDto.setState(campus.getState().getName()); // Assumes getter
//	        }
//	         if (campus.getZone() != null) {
//	            aDto.setZone(campus.getZone().getName()); // Assumes getter
//	        }
//	        dto.setAddressInfo(aDto);

	        return dto;
	    }
	    
	    public List<String> getQualificationNamesByPayrollId(String payrollId) {
	        Optional<Employee> employee = employeeRepository.findByPayrollId(payrollId);
	        
	        List<EmpQualification> qualifications = empQualificationRepository
	                .findActiveQualificationsByEmployee(employee);

	        return qualifications.stream()
	                .map(eq -> eq.getQualificationId().getQualificationName()) // Assumes getQualificationName()
	                .distinct()
	                .collect(Collectors.toList());
	    }

	    /**
	     * API 2: Gets the details for a specific qualification name.
	     */
	    public List<QualificationDetailsDto> getQualificationsByPayrollId(String payrollId) {
	        List<EmpQualification> qualifications = empQualificationRepository.findByEmployeePayrollId(payrollId);

	        return qualifications.stream().map(eq -> {
	            QualificationDetailsDto dto = new QualificationDetailsDto();
	            dto.setQualificationName(eq.getQualificationId().getQualificationName());
	            dto.setQualificationDegree(eq.getQualificationDegreeId().getDegreeName());
	            dto.setSpecialization(eq.getSpecialization());
	            dto.setInstitute(eq.getInstitute());
	            dto.setUniversity(eq.getUniversity());
	            dto.setPassedoutYear(eq.getPassedoutYear());
	            return dto;
	        }).collect(Collectors.toList());
	    }
}
