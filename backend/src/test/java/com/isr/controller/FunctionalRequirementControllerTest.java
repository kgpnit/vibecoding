package com.isr.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.isr.dto.FunctionalRequirementDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureWebMvc
class FunctionalRequirementControllerTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Test
    void testCreateFunctionalRequirement() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        
        FunctionalRequirementDTO dto = new FunctionalRequirementDTO();
        dto.setFunctionalRequirement("Test functional requirement");
        dto.setLeanIX("Test LeanIX data");

        ObjectMapper objectMapper = new ObjectMapper();
        String json = objectMapper.writeValueAsString(dto);

        mockMvc.perform(post("/api/functional-requirements")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk());
    }
} 