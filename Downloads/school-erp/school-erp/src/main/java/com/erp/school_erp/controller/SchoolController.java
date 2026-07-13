package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.School;
import com.erp.school_erp.service.SchoolService;

@RestController
@RequestMapping("/schools")
public class SchoolController {

    private final SchoolService service;

    public SchoolController(SchoolService service) {
        this.service = service;
    }

    @PostMapping
    public School saveSchool(@RequestBody School school) {
        return service.saveSchool(school);
    }

    @GetMapping
    public List<School> getAllSchools() {
        return service.getAllSchools();
    }
    
    @GetMapping("/{id}")
    public School getSchoolById(@PathVariable Long id) {
        return service.getSchoolById(id);
    }
    
    @PutMapping("/{id}")
    public School updateSchool(@PathVariable Long id,
                               @RequestBody School school) {
        return service.updateSchool(id, school);
    }
    @DeleteMapping("/{id}")
    public String deleteSchool(@PathVariable Long id) {
        service.deleteSchool(id);
        return "School Deleted Successfully";
    }
}