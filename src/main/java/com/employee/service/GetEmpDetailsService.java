package com.employee.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.dto.BankInfoGetDTO;
import com.employee.dto.CategoryInfoDTO;
import com.employee.dto.ChequeDetailsDto;
import com.employee.dto.EmpExperienceDetailsDTO;
import com.employee.dto.EmpFamilyDetailsDTO;
import com.employee.dto.EmployeeAgreementDetailsDto;
import com.employee.dto.EmployeeBankDetailsResponseDTO;
import com.employee.dto.ManagerDTO;
import com.employee.dto.ReferenceDTO;
import com.employee.dto.SkillTestResultDTO;
import com.employee.entity.BankDetails;
import com.employee.entity.EmpChequeDetails;
import com.employee.entity.EmpExperienceDetails;
import com.employee.entity.EmpProfileView;
import com.employee.entity.Employee;
import com.employee.entity.EmployeeOnboardingView;
import com.employee.entity.SkillTestApprovalView;
import com.employee.repository.BankDetailsRepository;
import com.employee.repository.EmpChequeDetailsRepository;
import com.employee.repository.EmpExperienceDetailsRepository;
import com.employee.repository.EmpFamilyDetailsRepository;
import com.employee.repository.EmpSubjectRepository;
import com.employee.repository.EmployeeOnboardingRepository;
import com.employee.repository.EmployeeProfileViewRepository;
import com.employee.repository.EmployeeRepository;
import com.employee.repository.SkillTestApprovalRepository;
import com.employee.repository.SkillTestResultRepository;

import jakarta.transaction.Transactional;

@Service
public class GetEmpDetailsService {
	
	@Autowired EmpFamilyDetailsRepository empFamilyDetailsRepo;
	@Autowired EmpExperienceDetailsRepository empExperienceDetailsRepo;
	@Autowired EmployeeRepository employeeRepo;
	@Autowired BankDetailsRepository bankDetailsRepository;
	@Autowired EmpSubjectRepository empSubjectRepository;
	@Autowired EmployeeProfileViewRepository profileRepo;
	@Autowired EmployeeOnboardingRepository  employeeOnboardingRepo;
	@Autowired SkillTestResultRepository skillTestResultRepository;
	@Autowired EmpChequeDetailsRepository empChequeDetailsRepository;
	@Autowired SkillTestApprovalRepository skillTestApprovalRepository;
	
	
	
	   public List<EmpFamilyDetailsDTO> getFamilyDetailsByEmpId(int empId) {
	        return empFamilyDetailsRepo.findFamilyDetailsByEmpId(empId);
	    }
	   
	  

	    
//	    public List<EmpExperienceDetailsDTO> getExperienceByTempPayrollId(String tempPayrollId) {
//	        
//	        
//	        List<EmpExperienceDetails> experiences = empExperienceDetailsRepo.findByEmployeeTempPayrollId(tempPayrollId);
//
//	        // 2. Convert entities to DTOs (same logic as before)
//	        return experiences.stream()
//	            .map(entity -> {
//	                EmpExperienceDetailsDTO dto = new EmpExperienceDetailsDTO();
//	                
//	                dto.setCompanyName(entity.getPreOrzanigationName());
//	                dto.setDesignation(entity.getDesignation());
//	                dto.setLeavingReason(entity.getLeavingReason());
//	                dto.setNatureOfDuties(entity.getNatureOfDuties());
//	                dto.setCompanyAddress(entity.getCompanyAddr());
//
//	                if (entity.getDateOfJoin() != null) {
//	                    dto.setFromDate(entity.getDateOfJoin().toLocalDate());
//	                }
//	                if (entity.getDateOfLeave() != null) {
//	                    dto.setToDate(entity.getDateOfLeave().toLocalDate());
//	                }
//
//	                BigDecimal grossSalary = new BigDecimal(entity.getGrossSalary());
//	                dto.setCtc(grossSalary);
//	                dto.setGrossSalaryPerMonth(
//	                    grossSalary.divide(TWELVE, 2, RoundingMode.HALF_UP)
//	                );
//
//	                return dto;
//	            })
//	            .collect(Collectors.toList());
//	    }
	 
	   
	   

	    public List<EmpExperienceDetailsDTO> getExperienceByTempPayrollId(String tempPayrollId) {

	        List<EmpExperienceDetails> experienceList =
	                empExperienceDetailsRepo.findExperienceByTempPayrollId(tempPayrollId);

	        return experienceList.stream()
	                .map(this::convertToDTO)
	                .collect(Collectors.toList());
	    }

	    private EmpExperienceDetailsDTO convertToDTO(EmpExperienceDetails entity) {
	        EmpExperienceDetailsDTO dto = new EmpExperienceDetailsDTO();

	        dto.setCompanyName(entity.getPreOrzanigationName());
	        dto.setDesignation(entity.getDesignation());
	        dto.setFromDate(entity.getDateOfJoin().toLocalDate());
	        dto.setToDate(entity.getDateOfLeave().toLocalDate());
	        dto.setLeavingReason(entity.getLeavingReason());
	        dto.setCompanyAddress(entity.getCompanyAddr());
	        dto.setNatureOfDuties(entity.getNatureOfDuties());

	        // Assuming grossSalary = Annual CTC
	        BigDecimal ctc = BigDecimal.valueOf(entity.getGrossSalary());
	        dto.setCtc(ctc);
	        dto.setGrossSalaryPerMonth(ctc.divide(BigDecimal.valueOf(12), 2, RoundingMode.HALF_UP));

	        return dto;
	    }
	    
	    public List<CategoryInfoDTO> getCategoryInfo(String payrollId) {
	        return empSubjectRepository.findCategoryInfoByPayrollId(payrollId);
	    }
	    
	    public EmployeeBankDetailsResponseDTO getBankDetailsByTempPayrollId(String tempPayrollId) {

	        // Step 1: Get employee by tempPayrollId
	        Employee employee = employeeRepo.findByTempPayrollId(tempPayrollId)
	                .orElseThrow(() -> new RuntimeException("Employee not found for tempPayrollId: " + tempPayrollId));

	        // Step 2: Get all active bank details for that employee
	        List<BankDetails> bankDetailsList = bankDetailsRepository.findActiveBankDetailsByEmpId(employee.getEmpId());

	        if (bankDetailsList == null || bankDetailsList.isEmpty()) {
	            throw new RuntimeException("No bank details found for employee ID: " + employee.getEmpId());
	        }

	        // Step 3: Create response object
	        EmployeeBankDetailsResponseDTO response = new EmployeeBankDetailsResponseDTO();

	        // Step 4: Loop through bank details
	        for (BankDetails bd : bankDetailsList) {

	            BankInfoGetDTO dto = new BankInfoGetDTO();
	            dto.setBankName(bd.getBankName());
	            dto.setBankBranch(bd.getBankBranch());
	            dto.setPersonalAccountHolderName(bd.getBankHolderName());
	            dto.setPersonalAccountNumber(bd.getAccNo());
	            dto.setIfscCode(bd.getIfscCode());

	            String accType = bd.getAccType();

	            // --- For PERSONAL account ---
	            if ("PERSONAL".equalsIgnoreCase(accType)) {
	                response.setPersonalBankInfo(dto);
	            }

	            // --- For SALARY account ---
	            else if ("SALARY".equalsIgnoreCase(accType)) {

	                // Here we need paymentType (foreign key from EmpPaymentType)
	                if (bd.getEmpPaymentTypeId() != null) {
	                    dto.setPaymentType(bd.getEmpPaymentTypeId().getPaymentType());
	                } else {
	                    dto.setPaymentType("N/A");
	                }

	                // Set extra salary-related fields
	                dto.setIsSalaryLessThan40000("Yes"); // Optional logic based on salary amount
	                dto.setPayableAt("Date");

	                response.setSalaryAccountInfo(dto);
	            }
	        }

	        return response;
	    }
	    //EmployeeProfileView
	    public Optional<EmpProfileView> getProfileByTempPayrollId(String tempPayrollId) {
	        return profileRepo.findByTempPayrollId(tempPayrollId);
	    }
	    //EmployeeOnboardingView
	    public Optional<EmployeeOnboardingView> getEmployeeOnboardingByTempPayrollId(String tempPayrollId) {
	        return employeeOnboardingRepo.findByTempPayrollId(tempPayrollId);
	    }
	    
	    //MangerDetailsOf the employee
	    public ManagerDTO getManagerDetailsByTempPayrollId(String tempPayrollId) {
	        return employeeRepo.findByTempPayrollId(tempPayrollId)
	                .map(emp -> {
	                    Employee manager = emp.getEmployee_manager_id();
	                    if (manager == null) {
	                        return null; // or throw custom exception
	                    }

	                    return new ManagerDTO(
	                            manager.getFirst_name() + " " + manager.getLast_name(),
	                            manager.getEmail(),
	                            manager.getPrimary_mobile_no(),
	                            manager.getDesignation() != null ? manager.getDesignation().getDesignationName() : null,
	                            manager.getTempPayrollId()
	                    );
	                })
	                .orElse(null);
	    }
	    public ReferenceDTO getReferenceDetailsByTempPayrollId(String tempPayrollId) {
	        return employeeRepo.findByTempPayrollId(tempPayrollId)
	                .map(emp -> {
	                    Employee reference = emp.getEmployee_reference();
	                    if (reference == null) {
	                        return null; // or throw an exception like new EntityNotFoundException("No reference found");
	                    }

	                    return new ReferenceDTO(
	                            reference.getFirst_name() + " " + reference.getLast_name(),
	                            reference.getEmail(),
	                            reference.getPrimary_mobile_no(),
	                            reference.getDesignation() != null ? reference.getDesignation().getDesignationName() : null,
	                            reference.getTempPayrollId()
	                    );
	                })
	                .orElse(null);
	    }
	    
	    public List<SkillTestResultDTO> getSkillTestResultsByPayrollId(String tempPayrollId) {
	        return skillTestResultRepository.findSkillTestDetailsByPayrollId(tempPayrollId);
	    }

//	    @Transactional(readOnly = true)
	    public EmployeeAgreementDetailsDto getAgreementChequeInfo(String tempPayrollId) {
	        Optional<Employee> employeeOpt = employeeRepo.findByTempPayrollId(tempPayrollId);

	        if (employeeOpt.isEmpty()) {
	            throw new RuntimeException("Employee not found for tempPayrollId: " + tempPayrollId);
	        }

	        Employee employee = employeeOpt.get();

	        // Fetch all cheques linked to this employee
	        List<EmpChequeDetails> cheques = empChequeDetailsRepository.findByEmployeeEmpId(employee.getEmpId());

	        // Map cheque details to DTO list
	        List<ChequeDetailsDto> chequeDtos = cheques.stream()
	                .map(ch -> new ChequeDetailsDto(
	                        ch.getChequeNo(),
	                        ch.getChequeBankName(),
	                        ch.getChequeBankIfscCode()
	                ))
	                .collect(Collectors.toList());

	        // Build DTO
	        EmployeeAgreementDetailsDto dto = new EmployeeAgreementDetailsDto();
	        dto.setAgreementCompany(
	                employee.getAgreementOrgId() != null ? employee.getAgreementOrgId().getOrganizationName() : null);
	        dto.setAgreementType(employee.getAgreementType());
	        dto.setNoOfCheques(chequeDtos.size());
	        dto.setCheques(chequeDtos);

	        return dto;
	    }
	    
	    
	    public Optional<SkillTestApprovalView> getSkillTestApprovalDetails(String tempEmployeeId) {
	        // Just call the built-in findById method from the JpaRepository
	        return skillTestApprovalRepository.findById(tempEmployeeId);
	    }
	    
	    
	    
}
