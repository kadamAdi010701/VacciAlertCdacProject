package com.example.demo.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.dto.PendingVaccinationDTO;
import com.example.demo.entities.ChildVaccineRecord;

public interface ChildVaccineRecordRepository extends JpaRepository<ChildVaccineRecord, Integer> {

    @Query("SELECT cvr FROM ChildVaccineRecord cvr WHERE cvr.id = :id AND cvr.vaccine IS NULL")
    Optional<ChildVaccineRecord> findIfVaccineNotAssigned(@Param("id") int id);

    @Query("SELECT new com.example.demo.dto.PendingVaccinationDTO( " +
    	       "cvr.id, ch.id, ch.childName, p.firstName || ' ' || p.lastName, 0, '', cvr.nextDueDate) " +
    	       "FROM ChildVaccineRecord cvr " +
    	       "JOIN cvr.child ch " +
    	       "JOIN ch.parent p " +
    	       "WHERE cvr.vaccine IS NULL")
    	List<PendingVaccinationDTO> findAllChildrenWithoutVaccineAssigned();

}
