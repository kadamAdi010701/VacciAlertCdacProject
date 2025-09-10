package com.example.demo.entities;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "vaccines")
public class Vaccine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "vaccine_id")
    private int id;

    @Column(name = "vaccine_name")
    private String vaccineName;

    @Column(name = "description")
    private String description;

    @Column(name = "age_group")
    private String ageGroup;

    @OneToMany(mappedBy = "vaccine", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<ChildVaccineRecord> vaccinationRecords;
    
    public int getid() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVaccineName() {
        return vaccineName;
    }

    public void setVaccineName(String vaccineName) {
        this.vaccineName = vaccineName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAgeGroup() {
        return ageGroup;
    }

    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }

    public List<ChildVaccineRecord> getVaccinationRecords() {
        return vaccinationRecords;
    }

    public void setVaccinationRecords(List<ChildVaccineRecord> vaccinationRecords) {
        this.vaccinationRecords = vaccinationRecords;
    }
}
