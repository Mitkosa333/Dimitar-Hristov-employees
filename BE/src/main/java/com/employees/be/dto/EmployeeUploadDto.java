package com.employees.be.dto;

import java.time.LocalDate;

public record EmployeeUploadDto(
    Integer employeeId, Integer projectId, LocalDate dateFrom, LocalDate dateTo) {}
