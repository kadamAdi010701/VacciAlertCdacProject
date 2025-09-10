package com.example.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.demo.entities.Hospital;

@Repository
public interface HospitalRepository extends JpaRepository<Hospital, Integer> {
    
    @Query("SELECT h FROM Hospital h WHERE h.user.userId = :userId")
    Hospital getHospitalByUserId(@Param("userId") int userId);
}
