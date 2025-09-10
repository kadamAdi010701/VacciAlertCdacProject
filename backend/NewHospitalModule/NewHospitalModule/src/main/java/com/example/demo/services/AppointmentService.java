package com.example.demo.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.AppointmentDTO;
import com.example.demo.entities.ChildVaccineRecord;
import com.example.demo.repositories.ChildVaccineRecordRepository;

@Service
public class AppointmentService {

    @Autowired
    private ChildVaccineRecordRepository recordRepo;

    public List<AppointmentDTO> getAllAppointments() {
        List<ChildVaccineRecord> records = recordRepo.findAll();

        return records.stream().map(record -> new AppointmentDTO(
                record.getChild().getId(),
                record.getChild().getChildName(),
                record.getVaccine().getVaccineName(),
                record.getNextDueDate()
        )).collect(Collectors.toList());
    }
}
