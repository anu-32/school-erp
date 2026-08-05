package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.School;
import com.erp.school_erp.repository.SchoolRepository;

@Service
public class SchoolService {

    private final SchoolRepository repository;


    public SchoolService(SchoolRepository repository) {
        this.repository = repository;
    }


    // Create School
    public School saveSchool(School school) {

        if(repository.existsBySchoolName(school.getSchoolName())) {
            throw new RuntimeException("School already exists");
        }

        return repository.save(school);
    }


    // Manage School List
    public List<School> getAllSchools() {

        return repository.findAll();
    }


    // Get School By Id
    public School getSchoolById(Long id) {

        return repository.findById(id)
                .orElse(null);
    }


    // Update School Details
    public School updateSchool(Long id, School school) {

        School existingSchool = repository.findById(id)
                .orElse(null);


        if(existingSchool != null) {

            existingSchool.setSchoolName(school.getSchoolName());
            existingSchool.setAddress(school.getAddress());
            existingSchool.setEmail(school.getEmail());
            existingSchool.setPhoneNumber(school.getPhoneNumber());

            return repository.save(existingSchool);
        }

        return null;
    }


    // Activate School
    public School activateSchool(Long id) {

        School school = repository.findById(id)
                .orElse(null);


        if(school != null) {

            school.setStatus("ACTIVE");

            return repository.save(school);
        }

        return null;
    }


    // Deactivate School
    public School deactivateSchool(Long id) {

        School school = repository.findById(id)
                .orElse(null);


        if(school != null) {

            school.setStatus("INACTIVE");

            return repository.save(school);
        }

        return null;
    }


    // Active Schools
    public List<School> getActiveSchools() {

        return repository.findByStatus("ACTIVE");
    }


    // Inactive Schools
    public List<School> getInactiveSchools() {

        return repository.findByStatus("INACTIVE");
    }

}