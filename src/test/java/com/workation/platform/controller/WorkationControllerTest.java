package com.workation.platform.controller;

import com.workation.platform.model.Workation;
import com.workation.platform.service.WorkationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Arrays;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(WorkationController.class)
class WorkationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private WorkationService service;

    @Test
    void shouldReturnWorkations() throws Exception {
        Workation workation = new Workation();
        workation.setWorkationId("w1");
        workation.setEmployee("Steffen Jacobs");
        workation.setOrigin("Germany");
        workation.setDestination("United States");
        workation.setStart(LocalDate.parse("2024-01-02"));
        workation.setEnd(LocalDate.parse("2024-12-31"));
        workation.setWorkingDays(65);
        workation.setRisk("HIGH");

        when(service.getAllWorkations()).thenReturn(Arrays.asList(workation));

        mockMvc.perform(get("/workflex/workation"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].destination").value("United States"));
    }
}