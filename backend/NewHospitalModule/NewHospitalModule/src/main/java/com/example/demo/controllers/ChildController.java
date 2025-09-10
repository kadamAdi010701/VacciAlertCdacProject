package com.example.demo.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ChildInfoDTO;
import com.example.demo.services.ChildService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class ChildController {

    @Autowired
    private ChildService childService;

    @GetMapping("/searchChildByAadhar")
    public List<ChildInfoDTO> searchChildByAadhar(@RequestParam String aadharNumber) {
        return childService.searchChildByParentAadhar(aadharNumber);
    }
}
