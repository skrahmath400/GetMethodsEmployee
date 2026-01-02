package com.employee.repository;

import com.employee.entity.CostCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CostCenterRepository extends JpaRepository<CostCenter, Integer> {
//    List<CostCenter> findByIsActive(int isActive);
}
