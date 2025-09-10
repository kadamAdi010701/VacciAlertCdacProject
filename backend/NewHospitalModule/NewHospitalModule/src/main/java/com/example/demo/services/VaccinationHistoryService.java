package com.example.demo.services;

import com.example.demo.dto.VaccinHistoryDTO;
import com.example.demo.dto.VaccinHistoryDTO;
import com.example.demo.entities.ChildVaccineRecord;
import com.example.demo.repositories.ChildVaccineRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class VaccinationHistoryService {

    @Autowired
    private ChildVaccineRecordRepository recordRepo;

    public List<VaccinHistoryDTO> getAllVaccinationRecords() {
        List<ChildVaccineRecord> records = recordRepo.findAll();
        List<VaccinHistoryDTO> dtos = new ArrayList<>();

        for (ChildVaccineRecord record : records) {
            VaccinHistoryDTO dto = new VaccinHistoryDTO(
                record.getChild().getId(),
                record.getChild().getChildName(),
                record.getVaccine().getVaccineName(),
                record.getDateGiven()
            );
            dtos.add(dto);
        }

        return dtos;
    }
}
