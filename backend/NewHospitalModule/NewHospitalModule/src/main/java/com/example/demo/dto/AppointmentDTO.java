package com.example.demo.dto;

import java.util.Date;

public class AppointmentDTO {
    private int childId;
    private String childName;
    private String vaccineName;
    private Date nextDueDate;

  
    public AppointmentDTO(int childId, String childName, String vaccineName, Date nextDueDate) {
        this.childId = childId;
        this.childName = childName;
        this.vaccineName = vaccineName;
        this.nextDueDate = nextDueDate;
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

    public String getVaccineName() {
        return vaccineName;
    }

    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }

    public Date getNextDueDate() {
        return nextDueDate;
    }

    public void setNextDueDate(Date nextDueDate) {
        this.nextDueDate = nextDueDate;
    }
}
