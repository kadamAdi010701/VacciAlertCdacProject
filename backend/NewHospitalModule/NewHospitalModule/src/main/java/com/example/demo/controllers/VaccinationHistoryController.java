package com.example.demo.controllers;

import com.example.demo.dto.VaccinHistoryDTO;
import com.example.demo.services.VaccinationHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vaccination_history")
public class VaccinationHistoryController {

    @Autowired
    private VaccinationHistoryService service;

    @GetMapping
    public List<VaccinHistoryDTO> getAllRecords() {
        return service.getAllVaccinationRecords();
    }
}
