package com.employee.repository;

//import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

//import com.employee.dto.GenericDropdownDTO;
import com.employee.entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

	@Query("SELECT d FROM Department d WHERE d.departmentId = :id AND d.isActive = :isActive")
	Optional<Department> findByIdAndIsActive(@Param("id") Integer id, @Param("isActive") Integer isActive);



	 List<Department> findByEmpTypeId_EmpTypeIdAndIsActive(int empTypeId, Integer isActive);
}

