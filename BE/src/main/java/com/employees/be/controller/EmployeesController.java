package com.employees.be.controller;

import com.employees.be.service.CsvProcessingService;
import com.opencsv.exceptions.CsvException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeesController {

  private final CsvProcessingService csvProcessingService;

  @Autowired
  public EmployeesController(CsvProcessingService csvProcessingService) {
    this.csvProcessingService = csvProcessingService;
  }

  @PostMapping("/upload-csv")
  public ResponseEntity<Map<String, Object>> uploadEmployeesCsv(
      @RequestParam("file") MultipartFile file,
      @RequestParam(value = "dateFormat", required = false) String dateFormat)
      throws IOException, CsvException, ParseException {
    Map<String, Object> response = csvProcessingService.processAndSaveCsvFile(file, dateFormat);
    return ResponseEntity.ok(response);
  }

  @GetMapping("/longest-working-colleagues")
  public ResponseEntity<List<Integer>> getLongestWorkingColleagues() {
    List<Integer> colleagueIds = csvProcessingService.findLongestWorkingColleagues();
    return ResponseEntity.ok(colleagueIds);
  }
}
