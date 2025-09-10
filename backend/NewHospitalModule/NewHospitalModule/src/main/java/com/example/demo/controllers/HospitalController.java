package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.Hospital;
//import com.example.demo.entities.HospitalReg;
import com.example.demo.entities.Login;
import com.example.demo.entities.Role;
import com.example.demo.services.HospitalService;
import com.example.demo.services.LoginService;
import com.example.demo.services.RoleService;

@CrossOrigin(origins="http://localhost:3000")
@RestController
public class HospitalController {
	
	@Autowired
	HospitalService hservice;
	
	@Autowired
	LoginService lservice;
	
	@Autowired
	RoleService rservice;
	
	@GetMapping("/getHospital/{userId}")
	public Hospital getHospital(@PathVariable int userId) {
	    return hservice.getHospitalByUserId(userId);
	}

}
