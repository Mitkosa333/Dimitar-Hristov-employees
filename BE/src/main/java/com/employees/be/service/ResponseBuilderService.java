package com.employees.be.service;

import com.employees.be.model.Employment;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ResponseBuilderService {

  public Map<String, Object> buildCsvUploadSuccessResponse(
      List<Employment> savedEmployments, int employeeCount) {
    Map<String, Object> response = new HashMap<>();
    response.put("success", true);
    response.put(
        "message",
        "Previous data deleted and CSV file uploaded, parsed and saved to database successfully");
    response.put("employeeCount", employeeCount);
    response.put("savedEmployments", savedEmployments.size());
    response.put("employments", savedEmployments);
    return response;
  }
}
