package com.example.demo.services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ChildInfoDTO;
import com.example.demo.entities.Child;
import com.example.demo.repositories.ChildRepository;

@Service
public class ChildService {

    @Autowired
    private ChildRepository childRepository;

    public List<ChildInfoDTO> searchChildByParentAadhar(String aadharNumber) {
        List<Child> children = childRepository.findChildrenByParentAadhar(aadharNumber);

        return children.stream().map(child -> {
            ChildInfoDTO dto = new ChildInfoDTO();
            dto.setChildId(child.getId());
            dto.setChildName(child.getChildName());
            dto.setDob(child.getDob()); // assuming dob exists in Child entity
            dto.setGender(child.getGender()); // assuming gender exists
            dto.setParentName(child.getParent().getFirstName() + " " + child.getParent().getLastName());
            return dto;
        }).collect(Collectors.toList());
    }
}
