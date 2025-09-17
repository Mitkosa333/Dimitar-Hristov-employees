package com.employees.be.service;

import com.employees.be.dto.EmployeeUploadDto;
import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CsvEmployeeService {

  private static final String DEFAULT_PATTERN = "yyyy-MM-dd";

  public List<EmployeeUploadDto> parseCsvFile(MultipartFile file, String dateFormatPattern)
      throws IOException, CsvException {
    List<EmployeeUploadDto> employees = new ArrayList<>();
    String effectivePattern =
        (dateFormatPattern == null || dateFormatPattern.isBlank())
            ? DEFAULT_PATTERN
            : dateFormatPattern.trim();
    DateTimeFormatter formatter;
    try {
      formatter = DateTimeFormatter.ofPattern(effectivePattern);
    } catch (IllegalArgumentException ex) {
      throw new IllegalArgumentException("Invalid date format pattern: " + effectivePattern);
    }

    try (CSVReader reader = new CSVReader(new InputStreamReader(file.getInputStream()))) {
      List<String[]> records = reader.readAll();

      if (records.isEmpty()) {
        throw new IllegalArgumentException("CSV file is empty");
      }

      boolean hasHeader = isHeaderRow(records.getFirst());
      int startIndex = hasHeader ? 1 : 0;

      for (int i = startIndex; i < records.size(); i++) {
        String[] record = records.get(i);
        int rowNumber = i + 1;

        if (isEmptyRow(record)) {
          continue;
        }

        if (record.length < 4) {
          throw new IllegalArgumentException(
              "Invalid CSV format at row "
                  + rowNumber
                  + ". Expected 4 columns: employeeId, projectId, dateFrom, dateTo");
        }

        try {
          Integer employeeId = parseInteger(record[0], "employeeId", rowNumber);
          Integer projectId = parseInteger(record[1], "projectId", rowNumber);
          LocalDate dateFrom = parseDate(record[2], "dateFrom", rowNumber, false, formatter);
          LocalDate dateTo = parseDate(record[3], "dateTo", rowNumber, true, formatter);

          if (dateTo != null && dateFrom.isAfter(dateTo)) {
            throw new IllegalArgumentException(
                "dateFrom cannot be after dateTo at row " + rowNumber);
          }

          EmployeeUploadDto dto = new EmployeeUploadDto(employeeId, projectId, dateFrom, dateTo);
          employees.add(dto);
        } catch (Exception e) {
          throw new IllegalArgumentException(
              "Error parsing row " + rowNumber + ": " + e.getMessage(), e);
        }
      }
    }

    if (employees.isEmpty()) {
      throw new IllegalArgumentException("CSV file contains no valid employee data");
    }

    return employees;
  }

  private boolean isHeaderRow(String[] firstRow) {
    if (firstRow.length < 4) return false;

    String[] expectedHeaders = {"employeeId", "projectId", "dateFrom", "dateTo"};
    for (int i = 0; i < expectedHeaders.length; i++) {
      if (expectedHeaders[i].equalsIgnoreCase(firstRow[i].trim())) {
        return true;
      }
    }
    return false;
  }

  private boolean isEmptyRow(String[] record) {
    for (String field : record) {
      if (field != null && !field.trim().isEmpty()) {
        return false;
      }
    }
    return true;
  }

  private Integer parseInteger(String value, String fieldName, int row) {
    if (value == null || value.trim().isEmpty()) {
      throw new IllegalArgumentException(fieldName + " cannot be empty at row " + row);
    }

    value = value.trim();

    try {
      return Integer.valueOf(value);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException(
          fieldName + " must be a valid integer at row " + row + ". Got: " + value);
    }
  }

  private LocalDate parseDate(
      String value, String fieldName, int row, boolean allowNull, DateTimeFormatter formatter) {
    if (value == null || value.trim().isEmpty() || "NULL".equalsIgnoreCase(value.trim())) {
      if (allowNull) {
        return null;
      } else {
        throw new IllegalArgumentException(fieldName + " cannot be empty at row " + row);
      }
    }

    value = value.trim();

    try {
      return LocalDate.parse(value, formatter);
    } catch (DateTimeParseException e) {
      throw new IllegalArgumentException(
          fieldName
              + " must match date format '"
              + formatter
              + "' at row "
              + row
              + ". Got: "
              + value);
    }
  }

  public void validateFile(MultipartFile file) {
    if (file.isEmpty()) {
      throw new IllegalArgumentException("File cannot be empty");
    }

    String contentType = file.getContentType();
    String filename = file.getOriginalFilename();

    if (filename == null || !filename.toLowerCase().endsWith(".csv")) {
      throw new IllegalArgumentException("File must be a CSV file");
    }

    if (contentType != null
        && !contentType.equals("text/csv")
        && !contentType.equals("application/csv")) {
      if (!contentType.equals("text/plain")) {
        throw new IllegalArgumentException("Invalid file type. Expected CSV file");
      }
    }

    if (file.getSize() > 10 * 1024 * 1024) {
      throw new IllegalArgumentException("File size cannot exceed 10MB");
    }
  }
}
