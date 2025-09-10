package com.example.demo.dto;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class PendingVaccinationDTO {
    private int childVaccineId;
    private int childId;
    private String childName;
    private String parentName;
    private int vaccineId;
    private String vaccineName;
    private LocalDate nextDueDate;

    // Constructor with Date param for nextDueDate from JPQL
    public PendingVaccinationDTO(int childVaccineId, int childId, String childName, String parentName,
                                 int vaccineId, String vaccineName, Date nextDueDate) {
        this.childVaccineId = childVaccineId;
        this.childId = childId;
        this.childName = childName;
        this.parentName = parentName;
        this.vaccineId = vaccineId;
        this.vaccineName = vaccineName;
        // Convert Date to LocalDate safely
        if (nextDueDate != null) {
            this.nextDueDate = nextDueDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }
    }

    // Getters & Setters remain same

    public int getChildVaccineId() {
        return childVaccineId;
    }

    public void setChildVaccineId(int childVaccineId) {
        this.childVaccineId = childVaccineId;
    }

    public int getChildId() {
        return childId;
    }

    public void setChildId(int childId) {
        this.childId = childId;
    }

    public String getChildName() {
        return childName;
    }

    public void setChildName(String childName) {
        this.childName = childName;
    }

    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }

    public int getVaccineId() {
        return vaccineId;
    }

    public void setVaccineId(int vaccineId) {
        this.vaccineId = vaccineId;
    }

    public String getVaccineName() {
        return vaccineName;
    }

    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }

    public LocalDate getNextDueDate() {
        return nextDueDate;
    }

    public void setNextDueDate(LocalDate nextDueDate) {
        this.nextDueDate = nextDueDate;
    }
}
