package com.employees.be.service;

import com.employees.be.dto.ColleagueIdsProjection;
import com.employees.be.dto.EmployeeUploadDto;
import com.employees.be.model.Employment;
import com.employees.be.repository.EmploymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmploymentDataService {

  private final EmploymentRepository employmentRepository;
  private final EmploymentMapper employmentMapper;

  @Autowired
  public EmploymentDataService(
      EmploymentRepository employmentRepository, EmploymentMapper employmentMapper) {
    this.employmentRepository = employmentRepository;
    this.employmentMapper = employmentMapper;
  }

  public List<Employment> saveEmployments(List<EmployeeUploadDto> employeeUploadDtos) {
    List<Employment> employments = employmentMapper.toEmployments(employeeUploadDtos);

    Iterable<Employment> savedEmployments = employmentRepository.saveAll(employments);

    List<Employment> result = new ArrayList<>();
    savedEmployments.forEach(result::add);

    return result;
  }

  public void deleteAllEmployments() {
    employmentRepository.deleteAll();
  }

  public List<Integer> findLongestWorkingColleagues() {
    List<ColleagueIdsProjection> results = employmentRepository.findLongestWorkingColleagueIds();
    List<Integer> colleagues = new ArrayList<>();

    if (!results.isEmpty()) {
      ColleagueIdsProjection result = results.getFirst();
      colleagues.add(result.getEmployeeId1());
      colleagues.add(result.getEmployeeId2());
    }

    return colleagues;
  }
}
