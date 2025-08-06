package com.isr.controller;

import com.isr.dto.FunctionalRequirementDTO;
import com.isr.model.FunctionalRequirement;
import com.isr.service.FunctionalRequirementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class FunctionalRequirementController {

    @Autowired
    private FunctionalRequirementService service;

    @PostMapping("/functional-requirements")
    public ResponseEntity<FunctionalRequirement> createFunctionalRequirement(
            @RequestBody FunctionalRequirementDTO dto) {
        FunctionalRequirement saved = service.saveFunctionalRequirement(dto);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/functional-requirements")
    public ResponseEntity<List<FunctionalRequirement>> getAllFunctionalRequirements() {
        List<FunctionalRequirement> requirements = service.getAllFunctionalRequirements();
        return ResponseEntity.ok(requirements);
    }

    @GetMapping("/functional-requirements/search")
    public ResponseEntity<List<FunctionalRequirement>> searchByLeanIX(
            @RequestParam String leanIX) {
        List<FunctionalRequirement> requirements = service.searchByLeanIX(leanIX);
        return ResponseEntity.ok(requirements);
    }
} 