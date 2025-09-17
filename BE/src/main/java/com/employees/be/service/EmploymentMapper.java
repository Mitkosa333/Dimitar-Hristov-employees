package com.employees.be.service;

import com.employees.be.dto.EmployeeUploadDto;
import com.employees.be.model.Employment;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmploymentMapper {

  public Employment toEmployment(EmployeeUploadDto dto) {
    Employment employment = new Employment();
    employment.setEmployeeId(dto.employeeId());
    employment.setProjectId(dto.projectId());
    employment.setDateFrom(dto.dateFrom());
    employment.setDateTo(dto.dateTo());
    return employment;
  }

  public List<Employment> toEmployments(List<EmployeeUploadDto> dtos) {
    return dtos.stream().map(this::toEmployment).collect(Collectors.toList());
  }
}
