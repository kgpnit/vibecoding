package com.isr.dto;

public class FunctionalRequirementDTO {
    private String functionalRequirement;
    private String leanIX;

    public FunctionalRequirementDTO() {
    }

    public FunctionalRequirementDTO(String functionalRequirement, String leanIX) {
        this.functionalRequirement = functionalRequirement;
        this.leanIX = leanIX;
    }

    public String getFunctionalRequirement() {
        return functionalRequirement;
    }

    public void setFunctionalRequirement(String functionalRequirement) {
        this.functionalRequirement = functionalRequirement;
    }

    public String getLeanIX() {
        return leanIX;
    }

    public void setLeanIX(String leanIX) {
        this.leanIX = leanIX;
    }

    @Override
    public String toString() {
        return "FunctionalRequirementDTO{" +
                "functionalRequirement='" + functionalRequirement + '\'' +
                ", leanIX='" + leanIX + '\'' +
                '}';
    }
} 