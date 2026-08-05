package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.Parent;
import com.erp.school_erp.service.ParentService;
import com.erp.school_erp.entity.Student;
import com.erp.school_erp.entity.Parent;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/parents")
public class ParentController {


    private final ParentService service;


    public ParentController(ParentService service) {
        this.service = service;
    }


    
    // Create Parent
   // @PreAuthorize("hasRole('PARENT')")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN')")
    @PostMapping
    public Parent saveParent(@RequestBody Parent parent) {

        return service.saveParent(parent);
    }


    // Get All Parents
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN')")
    @GetMapping
    public List<Parent> getAllParents() {

        return service.getAllParents();
    }


    // Get Parent By Id
    @GetMapping("/{id}")
    public Parent getParentById(@PathVariable Long id) {

        return service.getParentById(id);
    }


    // Update Parent
    @PutMapping("/{id}")
    public Parent updateParent(
            @PathVariable Long id,
            @RequestBody Parent parent) {

        return service.updateParent(id, parent);
    }

    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParent(@PathVariable Long id) {

        service.deleteParent(id);

        return ResponseEntity.noContent().build();
    }
    
    
}