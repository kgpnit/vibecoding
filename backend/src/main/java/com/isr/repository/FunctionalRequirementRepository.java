package com.isr.repository;

import com.isr.model.FunctionalRequirement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FunctionalRequirementRepository extends JpaRepository<FunctionalRequirement, Long> {
    List<FunctionalRequirement> findByLeanIXContainingIgnoreCase(String leanIX);
} 