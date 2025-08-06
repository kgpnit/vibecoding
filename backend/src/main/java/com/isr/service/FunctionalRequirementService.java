package com.isr.service;

import com.isr.dto.FunctionalRequirementDTO;
import com.isr.model.FunctionalRequirement;
import com.isr.repository.FunctionalRequirementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FunctionalRequirementService {

    @Autowired
    private FunctionalRequirementRepository repository;

    public FunctionalRequirement saveFunctionalRequirement(FunctionalRequirementDTO dto) {
        FunctionalRequirement functionalRequirement = new FunctionalRequirement(
                dto.getFunctionalRequirement(),
                dto.getLeanIX()
        );
        return repository.save(functionalRequirement);
    }

    public List<FunctionalRequirement> getAllFunctionalRequirements() {
        return repository.findAll();
    }

    public List<FunctionalRequirement> searchByLeanIX(String leanIX) {
        return repository.findByLeanIXContainingIgnoreCase(leanIX);
    }
} 