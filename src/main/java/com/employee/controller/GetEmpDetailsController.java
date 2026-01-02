package com.employee.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.dto.CategoryInfoDTO;
import com.employee.dto.EmpExperienceDetailsDTO;
import com.employee.dto.EmployeeAgreementDetailsDto;
import com.employee.dto.EmployeeBankDetailsResponseDTO;
import com.employee.dto.ManagerDTO;
import com.employee.dto.ReferenceDTO;
import com.employee.dto.SkillTestResultDTO;
import com.employee.entity.EmpProfileView;
import com.employee.entity.EmployeeOnboardingView;
import com.employee.entity.SkillTestApprovalView;
import com.employee.service.GetEmpDetailsService;

@RestController
@RequestMapping("/api/EmpDetails")
public class GetEmpDetailsController {
	
	@Autowired GetEmpDetailsService getEmpDetailsService;
	
//	@Autowired EmpExperienceDetailsRepository empExperienceDetailsRepo;
	
//    @GetMapping("/{empId}/family-details")
//    public List<EmpFamilyDetailsDTO> getFamilyDetails(@PathVariable int empId) {
//        return getEmpDetailsService.getFamilyDetailsByEmpId(empId);
//    }
  
	
	@GetMapping("/{tempPayrollId}/experience")
    public ResponseEntity<List<EmpExperienceDetailsDTO>> getEmployeeExperience(
            @PathVariable String tempPayrollId) {

        List<EmpExperienceDetailsDTO> dtoList = getEmpDetailsService.getExperienceByTempPayrollId(tempPayrollId);

        if (dtoList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(dtoList);
    }
	@GetMapping("/{payrollId}/category-info")
    public ResponseEntity<List<CategoryInfoDTO>> getCategoryInfo(
            @PathVariable String payrollId) {
        
        List<CategoryInfoDTO> categoryInfoList = getEmpDetailsService.getCategoryInfo(payrollId);

        if (categoryInfoList.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.ok(categoryInfoList);
    }
	
	
	 @GetMapping("/{tempPayrollId}/EmpBankDetails")
	    public ResponseEntity<?> getBankDetails(@PathVariable String tempPayrollId) {
	        EmployeeBankDetailsResponseDTO response = getEmpDetailsService.getBankDetailsByTempPayrollId(tempPayrollId);

	        if (response.getPersonalBankInfo() == null && response.getSalaryAccountInfo() == null) {
	            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	        }

	        return ResponseEntity.ok(response);
	    }
	 @GetMapping("/EmpProfileView/{tempPayrollId}")
	    public ResponseEntity<?> getProfileByTempPayrollId(@PathVariable String tempPayrollId) {
	        Optional<EmpProfileView> profile = getEmpDetailsService.getProfileByTempPayrollId(tempPayrollId);
	        if (profile.isPresent()) {
	            return ResponseEntity.ok(profile.get());
	        } else {
	            return ResponseEntity.status(404).body("No employee found for tempPayrollId: " + tempPayrollId);
	        }
	    }
	 
	   @GetMapping("/EmployeeOnboardingView/{tempPayrollId}")
	    public ResponseEntity<?> getOnboardingByTempPayrollId(@PathVariable String tempPayrollId) {
	        Optional<EmployeeOnboardingView> result = getEmpDetailsService.getEmployeeOnboardingByTempPayrollId(tempPayrollId);
	        if (result.isPresent()) {
	            return ResponseEntity.ok(result.get());
	        } else {
	            return ResponseEntity.status(404)
	                    .body("No onboarding details found for tempPayrollId: " + tempPayrollId);
	        }
	    }
	   
	   @GetMapping("/managerDetails/{tempPayrollId}")
	    public ResponseEntity<ManagerDTO> getManagerDetails(@PathVariable String tempPayrollId) {
	        ManagerDTO manager = getEmpDetailsService.getManagerDetailsByTempPayrollId(tempPayrollId);
	        return manager != null ? ResponseEntity.ok(manager) : ResponseEntity.notFound().build();
	    }

	    @GetMapping("/reference/{tempPayrollId}")
	    public ResponseEntity<ReferenceDTO> getReferenceDetails(@PathVariable String tempPayrollId) {
	        ReferenceDTO reference = getEmpDetailsService.getReferenceDetailsByTempPayrollId(tempPayrollId);
	        return reference != null ? ResponseEntity.ok(reference) : ResponseEntity.notFound().build();
	    }
	    

	    @GetMapping("/skillTestResult/{tempPayrollId}")
	    public List<SkillTestResultDTO> getSkillTestResults(@PathVariable String tempPayrollId) {
	        return getEmpDetailsService.getSkillTestResultsByPayrollId(tempPayrollId);
	    }
	    
	    @GetMapping("/agreement-cheque/{tempPayrollId}")
	    public EmployeeAgreementDetailsDto getAgreementChequeInfo(@PathVariable String tempPayrollId) {
	        return getEmpDetailsService.getAgreementChequeInfo(tempPayrollId);
	    }
	    
	    @GetMapping("/approval-details/{tempEmployeeId}")
	    public ResponseEntity<SkillTestApprovalView> getDetails(@PathVariable String tempEmployeeId) {
	        
	        Optional<SkillTestApprovalView> details = getEmpDetailsService.getSkillTestApprovalDetails(tempEmployeeId);

	        // This is a clean way to return 200 OK if the data exists,
	        // or 404 Not Found if it doesn't.
	        return details.map(ResponseEntity::ok)
	                      .orElseGet(() -> ResponseEntity.notFound().build());
	    }
}
