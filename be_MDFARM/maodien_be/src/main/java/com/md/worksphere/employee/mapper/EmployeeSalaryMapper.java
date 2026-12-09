package com.md.worksphere.employee.mapper;

import com.md.worksphere.employee.domain.EmployeeSalary;
import com.md.worksphere.employee.dto.response.EmployeeSalaryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface EmployeeSalaryMapper {

    @Mapping(target = "employeeId", source = "employee.id")
    @Mapping(target = "employeeName", source = "employee.fullName")
    EmployeeSalaryResponse toResponse(EmployeeSalary employeeSalary);
}

