package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.Parent;
import com.erp.school_erp.service.ParentService;
import com.erp.school_erp.entity.Student;
import com.erp.school_erp.entity.Parent;


@RestController
@RequestMapping("/parents")
public class ParentController {


    private final ParentService service;


    public ParentController(ParentService service) {
        this.service = service;
    }


    // Create Parent
    @PostMapping
    public Parent saveParent(@RequestBody Parent parent) {

        return service.saveParent(parent);
    }


    // Get All Parents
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


    // Delete Parent
    @DeleteMapping("/{id}")
    public String deleteParent(@PathVariable Long id) {

        service.deleteParent(id);

        return "Parent Deleted Successfully";
    }
    
}