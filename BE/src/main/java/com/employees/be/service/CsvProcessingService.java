package com.employees.be.service;

import com.employees.be.dto.EmployeeUploadDto;
import com.employees.be.model.Employment;
import com.opencsv.exceptions.CsvException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

@Service
public class CsvProcessingService {

  private final CsvEmployeeService csvEmployeeService;
  private final EmploymentDataService employmentDataService;
  private final ResponseBuilderService responseBuilderService;

  @Autowired
  public CsvProcessingService(
      CsvEmployeeService csvEmployeeService,
      EmploymentDataService employmentDataService,
      ResponseBuilderService responseBuilderService) {
    this.csvEmployeeService = csvEmployeeService;
    this.employmentDataService = employmentDataService;
    this.responseBuilderService = responseBuilderService;
  }

  @Transactional
  public Map<String, Object> processAndSaveCsvFile(MultipartFile file, String dateFormat)
      throws IOException, CsvException, ParseException {
    csvEmployeeService.validateFile(file);

    List<EmployeeUploadDto> employees = csvEmployeeService.parseCsvFile(file, dateFormat);

    employmentDataService.deleteAllEmployments();

    List<Employment> savedEmployments = employmentDataService.saveEmployments(employees);

    return responseBuilderService.buildCsvUploadSuccessResponse(savedEmployments, employees.size());
  }

  public List<Integer> findLongestWorkingColleagues() {
    return employmentDataService.findLongestWorkingColleagues();
  }
}
