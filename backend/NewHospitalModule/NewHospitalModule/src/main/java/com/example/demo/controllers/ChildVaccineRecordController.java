package com.example.demo.controllers;

import com.example.demo.dto.PendingVaccinationDTO;
import com.example.demo.services.ChildVaccineRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/child-vaccine")
public class ChildVaccineRecordController {

    @Autowired
    private ChildVaccineRecordService service;

    @PostMapping("/assign-vaccine")
    public ResponseEntity<String> assignVaccine(@RequestBody PendingVaccinationDTO dto) {
        int childVaccineId = dto.getChildVaccineId();
        int vaccineId = dto.getVaccineId();

        String result = service.assignVaccineToChild(childVaccineId, vaccineId);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/pending")
    public List<PendingVaccinationDTO> getPendingUnassigned() {
        return service.getAllChildrenPendingVaccine();
    }
}
