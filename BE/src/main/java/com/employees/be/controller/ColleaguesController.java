package com.employees.be.controller;

import com.employees.be.dto.ColleaguesDto;
import com.employees.be.service.ColleaguesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/colleagues")
public class ColleaguesController {

  private final ColleaguesService colleaguesService;

  @Autowired
  public ColleaguesController(ColleaguesService colleaguesService) {
    this.colleaguesService = colleaguesService;
  }

  @GetMapping("/collaborations")
  public ResponseEntity<List<ColleaguesDto>> getAllCollaborations() {
    List<ColleaguesDto> collaborations = colleaguesService.getAllColleagueCollaborations();
    return ResponseEntity.ok(collaborations);
  }
}
