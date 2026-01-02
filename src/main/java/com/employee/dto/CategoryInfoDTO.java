package com.employee.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryInfoDTO {
    private String empTypeName;
    private String subjectName;
    private String departmentName;
    private String designationName;
    private Integer agreedPeriodsPerWeek;
}


