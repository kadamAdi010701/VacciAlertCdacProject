package com.example.demo.dto;

import java.sql.Date;

public class ChildInfoDTO {
    private int childId;
    private String childName;
    private Date dob;
    private String gender;
    private String parentName;

   
    public ChildInfoDTO() {
    }

  
    public ChildInfoDTO(int childId, String childName, Date dob, String gender, String parentName) {
        this.childId = childId;
        this.childName = childName;
        this.dob = dob;
        this.gender = gender;
        this.parentName = parentName;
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

   
    public Date getDob() {
        return dob;
    }

    public void setDob(Date dob) {
        this.dob = dob;
    }

   
    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

  
    public String getParentName() {
        return parentName;
    }

    public void setParentName(String parentName) {
        this.parentName = parentName;
    }
}
