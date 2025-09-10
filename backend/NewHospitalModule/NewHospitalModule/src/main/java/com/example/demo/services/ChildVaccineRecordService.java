package com.example.demo.services;

import com.example.demo.dto.PendingVaccinationDTO;
import com.example.demo.entities.ChildVaccineRecord;
import com.example.demo.entities.Vaccine;
import com.example.demo.repositories.ChildVaccineRecordRepository;
import com.example.demo.repositories.VaccineRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ChildVaccineRecordService {

    @Autowired
    private ChildVaccineRecordRepository childVaccineRecordRepository;

    @Autowired
    private VaccineRepository vaccineRepository;

    // Assign vaccine to child record by IDs
    public String assignVaccineToChild(int childVaccineId, int vaccineId) {
        Optional<ChildVaccineRecord> recordOpt = childVaccineRecordRepository.findIfVaccineNotAssigned(childVaccineId);

        if (recordOpt.isEmpty()) {
            return "Record not found or vaccine already assigned";
        }

        ChildVaccineRecord record = recordOpt.get();

        Vaccine vaccine = vaccineRepository.findById(vaccineId)
            .orElseThrow(() -> new RuntimeException("Vaccine not found with id: " + vaccineId));

        record.setVaccine(vaccine);
        childVaccineRecordRepository.save(record);

        return "Vaccine assigned successfully";
    }

    // Convert entity to DTO
    public PendingVaccinationDTO convertToPendingVaccinationDTO(ChildVaccineRecord record) {
        return new PendingVaccinationDTO(
            record.getId(),
            record.getChild().getId(),
            record.getChild().getChildName(),
            record.getChild().getParent().getFirstName() + " " + record.getChild().getParent().getLastName(),
            record.getVaccine() != null ? record.getVaccine().getid() : 0,
            record.getVaccine() != null ? record.getVaccine().getVaccineName() : null,
            record.getNextDueDate()  // Pass java.util.Date directly, no conversion here
        );
    }

    // THIS IS THE MISSING METHOD: Fetch all pending vaccinations and convert to DTO list
    public List<PendingVaccinationDTO> getAllChildrenPendingVaccine() {
        return childVaccineRecordRepository.findAllChildrenWithoutVaccineAssigned();
    }


}
