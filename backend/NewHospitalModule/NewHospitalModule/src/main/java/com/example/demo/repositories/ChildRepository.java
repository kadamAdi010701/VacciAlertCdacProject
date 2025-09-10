package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entities.Child;

public interface ChildRepository extends JpaRepository<Child, Integer> {

    // Search children by parent's Aadhaar number
    @Query("SELECT c FROM Child c WHERE c.parent.aadharNumber = :aadharNumber")
    List<Child> findChildrenByParentAadhar(@Param("aadharNumber") String aadharNumber);
}
