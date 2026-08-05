package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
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


    // Create School
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @PostMapping
    public School saveSchool(@RequestBody School school) {

        return service.saveSchool(school);
    }


    // Manage School List
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN')")
    @GetMapping
    public List<School> getAllSchools() {

        return service.getAllSchools();
    }


    // Get School Details
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @GetMapping("/{id}")
    public School getSchoolById(@PathVariable Long id) {

        return service.getSchoolById(id);
    }


    // Update School
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @PutMapping("/{id}")
    public School updateSchool(
            @PathVariable Long id,
            @RequestBody School school) {

        return service.updateSchool(id, school);
    }


    // Activate School
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @PutMapping("/activate/{id}")
    public School activateSchool(@PathVariable Long id) {

        return service.activateSchool(id);
    }


    // Deactivate School
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @PutMapping("/deactivate/{id}")
    public School deactivateSchool(@PathVariable Long id) {

        return service.deactivateSchool(id);
    }


    // Active School List
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @GetMapping("/active")
    public List<School> getActiveSchools() {

        return service.getActiveSchools();
    }


    // Inactive School List
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @GetMapping("/inactive")
    public List<School> getInactiveSchools() {

        return service.getInactiveSchools();
    }

}