package com.employees.be.controller;

import com.employees.be.dto.ColleaguesDto;
import com.employees.be.service.ColleaguesService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(controllers = ColleaguesController.class)
class ColleaguesControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ColleaguesService colleaguesService;

    @Test
    void getAllCollaborations_returnsOkAndJsonBody() throws Exception {
        ColleaguesDto dto = new ColleaguesDto();
        dto.setEmployeeId1(1);
        dto.setEmployeeId2(2);
        dto.setProjectId(101);
        dto.setDaysWorked(15);

        when(colleaguesService.getAllColleagueCollaborations()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/colleagues/collaborations")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }
}


