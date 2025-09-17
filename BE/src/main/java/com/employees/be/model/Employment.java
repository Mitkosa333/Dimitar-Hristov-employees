package com.employees.be.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
public class Employment {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Integer id;

  @Getter @Setter private Integer employeeId;

  @Getter @Setter private Integer projectId;

  @Getter @Setter private LocalDate dateFrom;

  @Getter @Setter private LocalDate dateTo;
}
