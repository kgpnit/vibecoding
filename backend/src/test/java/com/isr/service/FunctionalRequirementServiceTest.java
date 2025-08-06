package com.isr.service;

import com.isr.dto.FunctionalRequirementDTO;
import com.isr.model.FunctionalRequirement;
import com.isr.repository.FunctionalRequirementRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FunctionalRequirementServiceTest {

    @Mock
    private FunctionalRequirementRepository repository;

    @InjectMocks
    private FunctionalRequirementService service;

    @Test
    void testSaveFunctionalRequirement() {
        // Given
        FunctionalRequirementDTO dto = new FunctionalRequirementDTO("Test requirement", "Test LeanIX");
        FunctionalRequirement savedEntity = new FunctionalRequirement("Test requirement", "Test LeanIX");
        savedEntity.setId(1L);
        
        when(repository.save(any(FunctionalRequirement.class))).thenReturn(savedEntity);

        // When
        FunctionalRequirement result = service.saveFunctionalRequirement(dto);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Test requirement", result.getFunctionalRequirement());
        assertEquals("Test LeanIX", result.getLeanIX());
    }

    @Test
    void testSearchByLeanIX() {
        // Given
        String searchTerm = "Test";
        List<FunctionalRequirement> expectedResults = Arrays.asList(
            new FunctionalRequirement("Req 1", "Test LeanIX 1"),
            new FunctionalRequirement("Req 2", "Test LeanIX 2")
        );
        
        when(repository.findByLeanIXContainingIgnoreCase(anyString())).thenReturn(expectedResults);

        // When
        List<FunctionalRequirement> results = service.searchByLeanIX(searchTerm);

        // Then
        assertNotNull(results);
        assertEquals(2, results.size());
        assertEquals("Test LeanIX 1", results.get(0).getLeanIX());
        assertEquals("Test LeanIX 2", results.get(1).getLeanIX());
    }
} 