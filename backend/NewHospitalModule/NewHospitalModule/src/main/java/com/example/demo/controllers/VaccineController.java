package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.UpdateVaccineDTO;
import com.example.demo.entities.Vaccine;
import com.example.demo.services.VaccineService;

@RestController
@RequestMapping("/api/vaccines")
@CrossOrigin(origins = "http://localhost:3000")
public class VaccineController {

    @Autowired
    private VaccineService vaccineService;

    @GetMapping
    public ResponseEntity<List<Vaccine>> getAllVaccines() {
        List<Vaccine> vaccines = vaccineService.getAllVaccines();
        return ResponseEntity.ok(vaccines);
    }

    @GetMapping("/{vaccineId}")
    public ResponseEntity<Vaccine> getVaccineById(@PathVariable int vaccineId) {
        return vaccineService.getVaccineById(vaccineId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/byName/{vaccineName}")
    public ResponseEntity<Vaccine> getVaccineByName(@PathVariable String vaccineName) {
        return vaccineService.getVaccineByName(vaccineName)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Vaccine> saveVaccine(@RequestBody Vaccine vaccine) {
        Vaccine savedVaccine = vaccineService.saveVaccine(vaccine);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedVaccine);
    }

    @PutMapping("/{vaccineId}")
    public ResponseEntity<Vaccine> updateVaccine(@PathVariable int vaccineId, @RequestBody Vaccine updatedVaccine) {
        return vaccineService.getVaccineById(vaccineId)
                .map(existingVaccine -> {
                    existingVaccine.setVaccineName(updatedVaccine.getVaccineName());
                    existingVaccine.setDescription(updatedVaccine.getDescription());
                    existingVaccine.setAgeGroup(updatedVaccine.getAgeGroup());
                    Vaccine savedVaccine = vaccineService.saveVaccine(existingVaccine);
                    return ResponseEntity.ok(savedVaccine);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/vaccineAvailability")
    public ResponseEntity<String> saveOrUpdateVaccine(@RequestBody UpdateVaccineDTO dto) {
        return vaccineService.updateOrAddVaccine(dto);
    }

}
