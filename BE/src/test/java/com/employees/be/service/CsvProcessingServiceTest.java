package com.employees.be.service;

import com.employees.be.dto.EmployeeUploadDto;
import com.employees.be.model.Employment;
import com.opencsv.exceptions.CsvException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CsvProcessingServiceTest {

    private CsvEmployeeService csvEmployeeService;
    private EmploymentDataService employmentDataService;
    private ResponseBuilderService responseBuilderService;
    private CsvProcessingService csvProcessingService;

    @BeforeEach
    void setUp() {
        csvEmployeeService = Mockito.mock(CsvEmployeeService.class);
        employmentDataService = Mockito.mock(EmploymentDataService.class);
        responseBuilderService = Mockito.mock(ResponseBuilderService.class);
        csvProcessingService = new CsvProcessingService(csvEmployeeService, employmentDataService, responseBuilderService);
    }

    @Test
    void processAndSaveCsvFile_happyPath() throws IOException, CsvException, ParseException {
        MultipartFile file = Mockito.mock(MultipartFile.class);

        List<EmployeeUploadDto> parsed = List.of(new EmployeeUploadDto(1, 101, null, null));
        List<Employment> saved = List.of(new Employment());
        Map<String, Object> expectedResponse = Map.of("success", true);

        // Arrange mocks
        doNothing().when(csvEmployeeService).validateFile(file);
        when(csvEmployeeService.parseCsvFile(eq(file), any())).thenReturn(parsed);
        doNothing().when(employmentDataService).deleteAllEmployments();
        when(employmentDataService.saveEmployments(parsed)).thenReturn(saved);
        when(responseBuilderService.buildCsvUploadSuccessResponse(saved, parsed.size())).thenReturn(expectedResponse);

        // Act
        Map<String, Object> response = csvProcessingService.processAndSaveCsvFile(file, null);

        // Assert
        assertThat(response).isEqualTo(expectedResponse);
        verify(csvEmployeeService).validateFile(file);
        verify(csvEmployeeService).parseCsvFile(eq(file), any());
        verify(employmentDataService).deleteAllEmployments();
        verify(employmentDataService).saveEmployments(parsed);
        verify(responseBuilderService).buildCsvUploadSuccessResponse(saved, parsed.size());
    }
}


