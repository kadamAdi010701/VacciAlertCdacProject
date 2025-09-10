package com.example.demo.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UpdateVaccineDTO;
import com.example.demo.entities.Vaccine;
import com.example.demo.repositories.VaccineRepository;

@Service
public class VaccineService {

    @Autowired
    private VaccineRepository vaccineRepo;

    public List<Vaccine> getAllVaccines() {
        return vaccineRepo.findAll();
    }

    public Optional<Vaccine> getVaccineById(int vaccineId) {
        return vaccineRepo.findById(vaccineId);
    }

    public Optional<Vaccine> getVaccineByName(String vaccineName) {
        return vaccineRepo.findByVaccineName(vaccineName);
    }

    public Vaccine saveVaccine(Vaccine vaccine) {
        return vaccineRepo.save(vaccine);
    }

    public Vaccine updateVaccine(int id, Vaccine updatedVaccine) {
        Optional<Vaccine> optional = vaccineRepo.findById(id);
        if (optional.isPresent()) {
            Vaccine existing = optional.get();
            existing.setVaccineName(updatedVaccine.getVaccineName());
            existing.setDescription(updatedVaccine.getDescription());
            existing.setAgeGroup(updatedVaccine.getAgeGroup());
            return vaccineRepo.save(existing);
        } else {
            throw new RuntimeException("Vaccine not found with id: " + id);
        }
    }

    // Improved method:
    public ResponseEntity<String> updateOrAddVaccine(UpdateVaccineDTO dto) {
        Vaccine vaccine;

        if (dto.getid() != 0) {  // Assuming getId() is the correct method (fix naming)
            Optional<Vaccine> optionalVaccine = vaccineRepo.findById(dto.getid());

            if (optionalVaccine.isPresent()) {
                // Update existing vaccine
                vaccine = optionalVaccine.get();
                vaccine.setVaccineName(dto.getVaccineName());
                vaccine.setDescription(dto.getDescription());
                vaccine.setAgeGroup(dto.getAgeGroup());
            } else {
                // ID provided but vaccine doesn't exist: create new without setting ID explicitly
                vaccine = new Vaccine();
                vaccine.setVaccineName(dto.getVaccineName());
                vaccine.setDescription(dto.getDescription());
                vaccine.setAgeGroup(dto.getAgeGroup());
            }
        } else {
            // No ID provided → create new vaccine
            vaccine = new Vaccine();
            vaccine.setVaccineName(dto.getVaccineName());
            vaccine.setDescription(dto.getDescription());
            vaccine.setAgeGroup(dto.getAgeGroup());
        }

        vaccineRepo.save(vaccine);
        return ResponseEntity.ok("Vaccine saved/updated successfully.");
    }

    public List<UpdateVaccineDTO> getAllVaccineAvailability() {
        List<Vaccine> vaccines = vaccineRepo.findAll();
        List<UpdateVaccineDTO> dtos = new ArrayList<>();

        for (Vaccine v : vaccines) {
            UpdateVaccineDTO dto = new UpdateVaccineDTO();
            dto.setId(v.getid()); // Make sure your Vaccine entity has getId() method properly named
            dto.setVaccineName(v.getVaccineName());
            dto.setDescription(v.getDescription());
            dto.setAgeGroup(v.getAgeGroup());
            dtos.add(dto);
        }

        return dtos;
    }
}
