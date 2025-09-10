package com.example.demo.dto;


import java.time.LocalDate;

public class VaccinHistoryDTO {
    private int childId;
    private String childName;
    private String vaccineName;
    private LocalDate dateGiven;

    public VaccinHistoryDTO(int childId, String childName, String vaccineName, LocalDate dateGiven) {
        this.childId = childId;
        this.childName = childName;
        this.vaccineName = vaccineName;
        this.dateGiven = dateGiven;
    }

   
    public int getChildId() { return childId; }
    public void setChildId(int childId) { this.childId = childId; }

    public String getChildName() { return childName; }
    public void setChildName(String childName) { this.childName = childName; }

    public String getVaccineName() { return vaccineName; }
    public void setVaccineName(String vaccineName) { this.vaccineName = vaccineName; }
    public LocalDate getDateGiven() { return dateGiven; }
    public void setDateGiven(LocalDate dateGiven) { this.dateGiven = dateGiven; }
}
