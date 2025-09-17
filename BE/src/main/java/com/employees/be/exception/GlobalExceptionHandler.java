package com.employees.be.exception;

import com.opencsv.exceptions.CsvException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.io.IOException;
import java.text.ParseException;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<Map<String, Object>> handleResourceNotFoundException(
      ResourceNotFoundException e) {
    Map<String, Object> response = new HashMap<>();
    response.put("success", false);
    response.put("error", e.getMessage());
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<Map<String, Object>> handleIllegalArgumentException(
      IllegalArgumentException e) {
    Map<String, Object> response = new HashMap<>();
    response.put("success", false);
    response.put("error", "Validation error: " + e.getMessage());
    return ResponseEntity.badRequest().body(response);
  }

  @ExceptionHandler(IOException.class)
  public ResponseEntity<Map<String, Object>> handleIOException(IOException e) {
    Map<String, Object> response = new HashMap<>();
    response.put("success", false);
    response.put("error", "Error reading file: " + e.getMessage());
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
  }

  @ExceptionHandler(CsvException.class)
  public ResponseEntity<Map<String, Object>> handleCsvException(CsvException e) {
    Map<String, Object> response = new HashMap<>();
    response.put("success", false);
    response.put("error", "CSV parsing error: " + e.getMessage());
    return ResponseEntity.badRequest().body(response);
  }

  @ExceptionHandler(ParseException.class)
  public ResponseEntity<Map<String, Object>> handleParseException(ParseException e) {
    Map<String, Object> response = new HashMap<>();
    response.put("success", false);
    response.put("error", "Date parsing error: " + e.getMessage());
    return ResponseEntity.badRequest().body(response);
  }

  @ExceptionHandler(MaxUploadSizeExceededException.class)
  public ResponseEntity<Map<String, Object>> handleMaxUploadSizeExceededException(
      MaxUploadSizeExceededException e) {
    Map<String, Object> response = new HashMap<>();
    response.put("success", false);
    response.put("error", "File size exceeds maximum allowed size");
    return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE).body(response);
  }

  @ExceptionHandler(RuntimeException.class)
  public ResponseEntity<Map<String, Object>> handleRuntimeException(RuntimeException e) {
    Map<String, Object> response = new HashMap<>();
    response.put("success", false);
    response.put("error", "Runtime error: " + e.getMessage());
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<Map<String, Object>> handleGenericException(Exception e) {
    Map<String, Object> response = new HashMap<>();
    response.put("success", false);
    response.put("error", "Unexpected error: " + e.getMessage());
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
  }
}
