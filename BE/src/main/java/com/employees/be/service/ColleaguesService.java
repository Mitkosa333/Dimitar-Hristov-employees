package com.employees.be.service;

import com.employees.be.dto.ColleagueCollaborationProjection;
import com.employees.be.dto.ColleaguesDto;
import com.employees.be.repository.ColleaguesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ColleaguesService {

  private final ColleaguesRepository colleaguesRepository;

  @Autowired
  public ColleaguesService(ColleaguesRepository colleaguesRepository) {
    this.colleaguesRepository = colleaguesRepository;
  }

  public List<ColleaguesDto> getAllColleagueCollaborations() {
    return colleaguesRepository.findAllColleagueCollaborations().stream()
        .map(this::mapToColleaguesDto)
        .collect(Collectors.toList());
  }

  private ColleaguesDto mapToColleaguesDto(ColleagueCollaborationProjection projection) {
    ColleaguesDto dto = new ColleaguesDto();
    dto.setEmployeeId1(projection.getEmployeeId1());
    dto.setEmployeeId2(projection.getEmployeeId2());
    dto.setProjectId(projection.getProjectId());
    dto.setDaysWorked(projection.getDaysWorked());
    return dto;
  }
}
