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

    public School saveSchool(School school) {
        return repository.save(school);
    }

    public List<School> getAllSchools() {
        return repository.findAll();
    }
    
    public School getSchoolById(Long id) {
        return repository.findById(id).orElse(null);
    }
    
    public School updateSchool(Long id, School school) {

        School existingSchool = repository.findById(id).orElse(null);

        if (existingSchool != null) {
            existingSchool.setSchoolName(school.getSchoolName());
            existingSchool.setAddress(school.getAddress());
            existingSchool.setStatus(school.getStatus());

            return repository.save(existingSchool);
        }

        return null;
    }
    public void deleteSchool(Long id) {
        repository.deleteById(id);
    }
    
}
