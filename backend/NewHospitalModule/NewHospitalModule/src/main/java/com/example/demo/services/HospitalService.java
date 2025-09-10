package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entities.Hospital;
import com.example.demo.repositories.HospitalRepository;

@Service
public class HospitalService {
    
    @Autowired
    private HospitalRepository hrepo;
    
    public Hospital getHospitalByUserId(int userId) {
        return hrepo.getHospitalByUserId(userId);
    }
    
    public Hospital saveHospital(Hospital h) {
        return hrepo.save(h);
    }
}
