package com.employees.be.service;

import com.employees.be.dto.ColleagueCollaborationProjection;
import com.employees.be.dto.ColleaguesDto;
import com.employees.be.repository.ColleaguesRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

class ColleaguesServiceTest {

    private ColleaguesRepository colleaguesRepository;
    private ColleaguesService colleaguesService;

    @BeforeEach
    void setUp() {
        colleaguesRepository = Mockito.mock(ColleaguesRepository.class);
        colleaguesService = new ColleaguesService(colleaguesRepository);
    }

    @Test
    void getAllColleagueCollaborations_mapsProjectionToDto() {
        // Arrange
        ColleagueCollaborationProjection projection = new TestProjection(1, 2, 101, 15);
        when(colleaguesRepository.findAllColleagueCollaborations())
                .thenReturn(List.of(projection));

        // Act
        List<ColleaguesDto> result = colleaguesService.getAllColleagueCollaborations();

        // Assert
        assertThat(result).hasSize(1);
        ColleaguesDto dto = result.getFirst();
        assertThat(dto.getEmployeeId1()).isEqualTo(1);
        assertThat(dto.getEmployeeId2()).isEqualTo(2);
        assertThat(dto.getProjectId()).isEqualTo(101);
        assertThat(dto.getDaysWorked()).isEqualTo(15);
    }

    private record TestProjection(Integer employeeId1, Integer employeeId2, Integer projectId,
                                  Integer daysWorked) implements ColleagueCollaborationProjection {
        @Override
        public Integer getEmployeeId1() { return employeeId1; }

        @Override
        public Integer getEmployeeId2() { return employeeId2; }

        @Override
        public Integer getProjectId() { return projectId; }

        @Override
        public Integer getDaysWorked() { return daysWorked; }
    }
}


