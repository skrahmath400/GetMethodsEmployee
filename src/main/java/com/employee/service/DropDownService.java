package com.employee.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.dto.CampusContactDTO;
import com.employee.dto.CampusDto;
import com.employee.dto.GenericDropdownDTO;
import com.employee.dto.OrganizationDTO;
import com.employee.entity.Department;
import com.employee.entity.EmployeeType;
import com.employee.entity.OrgBank;
import com.employee.entity.Subject;
import com.employee.repository.BuildingRepository;
import com.employee.repository.CampusContactRepository;
import com.employee.repository.CampusRepository;
import com.employee.repository.CmpsOrgRepository;
import com.employee.repository.CostCenterRepository;
import com.employee.repository.CountryRepository;
import com.employee.repository.DepartmentRepository;
import com.employee.repository.DesignationRepository;
import com.employee.repository.EmpLevelRepository;
import com.employee.repository.EmpPaymentTypeRepository;
import com.employee.repository.EmployeeRepository;
import com.employee.repository.EmployeeTypeRepository;
import com.employee.repository.GradeRepository;
import com.employee.repository.JoiningAsRepository;
import com.employee.repository.MaritalStatusRepository;
import com.employee.repository.ModeOfHiringRepository;
import com.employee.repository.OrgBankRepository;
import com.employee.repository.OrganizationRepository;
import com.employee.repository.QualificationDegreeRepository;
import com.employee.repository.QualificationRepository;
import com.employee.repository.StreamRepository;
import com.employee.repository.StructureRepository;
import com.employee.repository.SubjectRepository;
import com.employee.repository.WorkingModeRepository;

@Service
public class DropDownService {
	
	@Autowired MaritalStatusRepository  maritalStatusRepo;
	@Autowired QualificationRepository qualificationRepo;
	@Autowired WorkingModeRepository  workingModeRepo;
	@Autowired JoiningAsRepository joiningAsRepo;
	@Autowired ModeOfHiringRepository modeOfHiringRepo;
	@Autowired EmployeeTypeRepository employeeTypeRepo;
	@Autowired EmpPaymentTypeRepository employeePaymentTypeRepo;
	@Autowired DepartmentRepository departmentRepo;
	@Autowired DesignationRepository designationRepo;
	@Autowired CountryRepository countryRepo;
	@Autowired QualificationDegreeRepository qualificationDegreeRepo;
	@Autowired SubjectRepository subjectRepo;
	@Autowired GradeRepository gradeRepo;
	@Autowired CampusRepository campusRepository;
	@Autowired  CostCenterRepository costCenterRepo;
	@Autowired StructureRepository structureRepo;
	@Autowired OrganizationRepository organizationRepo;
	@Autowired CmpsOrgRepository cmpsOrgRepository;
	@Autowired BuildingRepository buildingRepository;
	@Autowired StreamRepository  streamRepository;
	@Autowired EmpLevelRepository empLevelRepository;
	@Autowired OrgBankRepository orgBankRepository;
	@Autowired EmployeeRepository employeeRepository;
	@Autowired CampusContactRepository campusContactRepository;
	
	
	private static final int ACTIVE_STATUS = 1;
	
	public List<GenericDropdownDTO> getMaritalStatusTypes() {
	    return maritalStatusRepo.findByIsActive(ACTIVE_STATUS).stream()
	            .map(t -> new GenericDropdownDTO(t.getMaritalStatusId(), t.getMaritalStatusType()))
	            .collect(Collectors.toList());
	}

    public List<GenericDropdownDTO> getQualificationTypes() {
        return qualificationRepo.findByIsActive(ACTIVE_STATUS).stream()
                .map(q -> new GenericDropdownDTO(q.getQualificationId(), q.getQualificationName()))
                .collect(Collectors.toList());
    }

    public List<GenericDropdownDTO> getWorkModeTypes() {
        return workingModeRepo.findByIsActive(ACTIVE_STATUS).stream()
                .map(m -> new GenericDropdownDTO(m.getEmpWorkModeId(), m.getWorkModeType()))
                .collect(Collectors.toList());
    }

    public List<GenericDropdownDTO> getJoinAsTypes() {
        return joiningAsRepo.findByIsActive(ACTIVE_STATUS).stream()
                .map(j -> new GenericDropdownDTO(j.getJoinTypeId(), j.getJoinType()))
                .collect(Collectors.toList());
    }

    public List<GenericDropdownDTO> getModeOfHiringTypes() {
        return modeOfHiringRepo.findByIsActive(ACTIVE_STATUS).stream()
                .map(m -> new GenericDropdownDTO(m.getModeOfHiringId(), m.getModeOfHiringName()))
                .collect(Collectors.toList());
    }

    public List<GenericDropdownDTO> getEmployeeTypes() {
        // This one was already correct, just fixed the getter name
        List<EmployeeType> activeEmpTypes = employeeTypeRepo.findByIsActive(ACTIVE_STATUS);
        return activeEmpTypes.stream()
                .map(type -> new GenericDropdownDTO(type.getEmpTypeId(), type.getEmpType()))
                .collect(Collectors.toList());
    }

    public List<GenericDropdownDTO> getEmployeePaymentTypes() {
        return employeePaymentTypeRepo.findByIsActive(ACTIVE_STATUS).stream()
                .map(p -> new GenericDropdownDTO(p.getEmpPaymentTypeId(), p.getPaymentType()))
                .collect(Collectors.toList());
    }
	   public List<GenericDropdownDTO> getActiveDepartmentsByEmpTypeId(int empTypeId) {
	        List<Department> departments = departmentRepo.findByEmpTypeId_EmpTypeIdAndIsActive(empTypeId, 1);

	        return departments.stream()
	                .map(dept -> new GenericDropdownDTO(dept.getDepartmentId(), dept.getDepartmentName()))
	                .collect(Collectors.toList());
	    }

	  public List<GenericDropdownDTO> getDesignations(int departmentId) {
		// TODO Auto-generated method stub
		  final int ACTIVE_STATUS = 1;
		return designationRepo.findByDepartmentId_DepartmentIdAndIsActive(departmentId,ACTIVE_STATUS)
				.stream()
				.map(d-> new GenericDropdownDTO(d.getDesignationId(), d.getDesignationName()))
				.collect(Collectors.toList());
	  }

	  public List<GenericDropdownDTO> getCountries() {
		// TODO Auto-generated method stub
		return countryRepo.findAll().stream().map(c -> new GenericDropdownDTO(c.getCountryId(), c.getCountryName()))
				.collect(Collectors.toList());
	  }

	  public List<GenericDropdownDTO> getDegrees(int qualificationId) {
			
		    final int ACTIVE_STATUS = 1;
		    
		    // This repository method now works because the entity fields match
			return qualificationDegreeRepo.findByQualification_QualificationIdAndIsActive(qualificationId, ACTIVE_STATUS)
					.stream()
					.map(d-> new GenericDropdownDTO(d.getQualificationDegreeId(), d.getDegreeName())) // Use new getters
					.collect(Collectors.toList());
		}
	  public List<GenericDropdownDTO> getSubjects() {
		    final int ACTIVE_STATUS = 1;
		    
		    // 1. Fetch all active subjects
		    List<Subject> activeSubjects = subjectRepo.findByIsActive(ACTIVE_STATUS);

		    // 2. Map to DTO (using the new camelCase getters)
		    return activeSubjects.stream()
		            .map(subject -> new GenericDropdownDTO(
		                subject.getSubjectId(), 
		                subject.getSubjectName()
		            ))
		            .collect(Collectors.toList());
		}
	  
	  public CampusDto getActiveCampusById(int campusId) {
	        return campusRepository.findActiveCampusById(campusId)
	                .orElseThrow(() -> new RuntimeException("Active campus not found for ID: " + campusId));
	    }

	    public List<GenericDropdownDTO> getActiveGrades() {
	        return gradeRepo.findByIsActive(1)
	                .stream()
	                .map(g -> new GenericDropdownDTO(g.getEmpGradeId(), g.getGradeName()))
	                .collect(Collectors.toList());
	    }

	    public List<GenericDropdownDTO> getActiveStructures() {
	        return structureRepo.findByIsActive(1)
	                .stream()
	                .map(s -> new GenericDropdownDTO(s.getEmpStructureId(), s.getStructureName()))
	                .collect(Collectors.toList());
	    }
	    


	    public List<GenericDropdownDTO> getCostCenters() {
	        return costCenterRepo.findAll()
	                .stream()
	                .map(c -> new GenericDropdownDTO(
	                        c.getCostCenterId(),
	                        c.getCostCenterName()
	                ))
	                .collect(Collectors.toList());
	    }


	    public List<OrganizationDTO> getAllActiveOrganizations() {
	        return organizationRepo.findByIsActive(1)
	                .stream()
	                .map(org -> new OrganizationDTO(org.getOrganizationId(), org.getOrganizationName(), org.getOrganizationType(), org.getOrganizationAddress(), org.getOrganizationCode(), org.getOrganizationHead()
	                ))
	                .collect(Collectors.toList());
	    }

	    public List<GenericDropdownDTO> getOrganizationsByCampusId(int campusId) {
	        return cmpsOrgRepository.findOrganizationsByCampusId(campusId);
	    }
	    
	    public List<GenericDropdownDTO> getBuildingsByCampusId(int campusId) {
	        return buildingRepository.findBuildingsByCampusId(campusId);
	    }
	    
	    public List<GenericDropdownDTO> getAllActiveStreams() {
	        return streamRepository.findAllActiveStreams();
	    }
	    
	    public List<GenericDropdownDTO> getAllActiveEmpLevels() {
	        return empLevelRepository.findAllActiveEmpLevels();
	    }
	    
	    public List<GenericDropdownDTO> getAllActiveBanks() {
	        List<OrgBank> activeBanks = orgBankRepository.findByIsActive(1);

	        // Convert to GenericDto
	        return activeBanks.stream()
	                .map(bank -> new GenericDropdownDTO (bank.getOrgBankId(), bank.getBankName()))
	                .collect(Collectors.toList());
	    }
	    public List<GenericDropdownDTO> getActiveEmployees() {
	        return employeeRepository.findByIsActive(1)
	                .stream()
	                .map(emp -> new GenericDropdownDTO(
	                        emp.getEmpId(),
	                        emp.getFirst_name() + " " + emp.getLast_name()
	                ))
	                .collect(Collectors.toList());
	    }

	    // ✅ 2. Get Inactive Employees (isActive = 0)
	    public List<GenericDropdownDTO> getInactiveEmployees() {
	        return employeeRepository.findByIsActive(0)
	                .stream()
	                .map(emp -> new GenericDropdownDTO(
	                        emp.getEmpId(),
	                        emp.getFirst_name() + " " + emp.getLast_name()
	                ))
	                .collect(Collectors.toList());
	    }
	    
	    public List<CampusContactDTO> getActiveContactsByCampusId(Integer campusId) {
	        // Now the service calls the repository
	        return campusContactRepository.findActiveContactsByCampusId(campusId);
	    }

}
