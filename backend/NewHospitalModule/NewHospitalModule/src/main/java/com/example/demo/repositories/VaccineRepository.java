package com.example.demo.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entities.Vaccine;

public interface VaccineRepository extends JpaRepository<Vaccine, Integer> {
	@Query("SELECT v.id, v.vaccineName FROM Vaccine v")
	Optional<Vaccine> findByVaccineName(@Param("name") String name);
	//Optional<Vaccine> findByVaccineName(String vaccineName);

}
